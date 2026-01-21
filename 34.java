import os

# 1. Git repo manzili
repo_path = "/path/to/your/repo"  # bu yerga o'z repongiz manzilini yozing

# 2. Commit xabari
commit_message = "Automated commit"

# 3. Git komandalarini ishga tushirish
os.chdir(repo_path)  # repoga kirish
os.system("git add .")  # barcha o'zgarishlarni qo'shish
os.system(f'git commit -m "{commit_message}"')  # commit qilish
os.system("git push")  # push qilish

print("✅ Commit va push bajarildi!")
