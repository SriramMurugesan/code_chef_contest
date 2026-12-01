import time

for i in range(1, 6):
    print(f"\rLoading {i * 20}%", end="")
    time.sleep(0.5)
print("Hello\rWorld")