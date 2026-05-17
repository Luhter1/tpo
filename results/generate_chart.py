import matplotlib
matplotlib.use('Agg')
import matplotlib.pyplot as plt
import csv
import os

RESULTS_DIR = '/home/luhter/tpo/results'
MAX_RESPONSE_TIME = 620

# Маппинг: (кол-во пользователей, имя файла)
STRESS_FILES = [
    (7,   'config3_load.csv'),
    (10,  'stress_10users.csv'),
    (20,  'stress_20users.csv'),
    (30,  'stress_30users.csv'),
    (40,  'stress_40users.csv'),
    (50,  'stress_50users.csv'),
    (60,  'stress_60users.csv'),
    (80,  'stress_80users.csv'),
    (100, 'stress_100users.csv'),
]

def read_elapsed_times(filepath):
    times = []
    with open(filepath, newline='') as f:
        reader = csv.DictReader(f)
        for row in reader:
            times.append(int(row['elapsed']))
    return times

users = []
avg_times = []
min_times = []
max_times = []

for num_users, filename in STRESS_FILES:
    filepath = os.path.join(RESULTS_DIR, filename)
    if not os.path.exists(filepath):
        print(f"Warning: {filepath} not found, skipping {num_users} users")
        continue
    times = read_elapsed_times(filepath)
    if not times:
        print(f"Warning: {filepath} is empty, skipping {num_users} users")
        continue
    users.append(num_users)
    avg_times.append(sum(times) / len(times))
    min_times.append(min(times))
    max_times.append(max(times))
    print(f"{num_users:>3} users ({filename}): avg={avg_times[-1]:.1f} ms, "
          f"min={min_times[-1]} ms, max={max_times[-1]} ms, requests={len(times)}")

fig, ax = plt.subplots(figsize=(10, 6))

ax.plot(users, avg_times, 'bo-', linewidth=2, markersize=8, label='Среднее время отклика')
ax.axhline(y=MAX_RESPONSE_TIME, color='r', linestyle='--', linewidth=2,
           label=f'Макс. допустимое время ({MAX_RESPONSE_TIME} мс)')
ax.axvline(x=60, color='g', linestyle=':', linewidth=1.5,
           label='Точка перелома (~60 пользователей)')

ax.set_xlabel('Количество параллельных пользователей', fontsize=12)
ax.set_ylabel('Среднее время отклика (мс)', fontsize=12)
ax.set_title('Стресс-тест Config 3 ($9700): Зависимость времени отклика от нагрузки', fontsize=14)
ax.legend(fontsize=10)
ax.grid(True, alpha=0.3)
ax.set_ylim(450, 800)

for u, t in zip(users, avg_times):
    ax.annotate(f'{t:.0f}', (u, t), textcoords="offset points", xytext=(0, 12),
                ha='center', fontsize=9)

plt.tight_layout()
plt.savefig(os.path.join(RESULTS_DIR, 'stress_test_chart.png'), dpi=150)
print(f"\nChart saved to {os.path.join(RESULTS_DIR, 'stress_test_chart.png')}")
