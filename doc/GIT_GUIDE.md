# Git 使用指南 - MyChain 项目

## 📋 快速命令参考

### 初始化和配置
```bash
# 配置用户信息（首次使用）
git config --global user.name "Your Name"
git config --global user.email "your.email@example.com"

# 查看配置
git config --list
```

### 基本工作流程
```bash
# 查看状态
git status

# 添加文件到暂存区
git add .                    # 添加所有文件
git add filename             # 添加特定文件
git add *.java              # 添加所有 Java 文件

# 提交更改
git commit -m "提交信息"

# 查看提交历史
git log
git log --oneline           # 简洁模式
git log --graph             # 图形化显示

# 查看差异
git diff                    # 查看未暂存的更改
git diff --staged           # 查看已暂存的更改
```

### 分支管理
```bash
# 创建分支
git branch feature/new-feature

# 切换分支
git checkout feature/new-feature

# 创建并切换分支（一步完成）
git checkout -b feature/new-feature

# 查看所有分支
git branch -a

# 合并分支
git checkout main
git merge feature/new-feature

# 删除分支
git branch -d feature/new-feature
```

### 远程仓库操作
```bash
# 添加远程仓库
git remote add origin https://github.com/yourusername/MyChain.git

# 查看远程仓库
git remote -v

# 推送到远程仓库
git push origin main        # 推送 main 分支
git push -u origin main     # 首次推送并设置上游

# 从远程仓库拉取
git pull origin main

# 克隆仓库
git clone https://github.com/yourusername/MyChain.git
```

## 🎯 推荐的提交信息格式

### 格式
```
<类型>: <简短描述>

<详细描述>（可选）

<相关问题>（可选）
```

### 类型
- `Add`: 添加新功能
- `Fix`: 修复 Bug
- `Docs`: 文档更新
- `Style`: 代码格式调整（不影响功能）
- `Refactor`: 代码重构
- `Test`: 添加测试
- `Chore`: 构建过程或辅助工具的变动

### 示例
```bash
git commit -m "Add: UTXO model implementation"
git commit -m "Fix: Hash calculation error in Block.java"
git commit -m "Docs: Update README with installation guide"
git commit -m "Refactor: Simplify transaction validation logic"
```

## 📦 首次提交步骤

```bash
# 1. 查看当前状态
git status

# 2. 添加所有文件
git add .

# 3. 提交
git commit -m "Initial commit: Basic blockchain with POW and transactions"

# 4. 创建 GitHub 仓库后，添加远程仓库
git remote add origin https://github.com/yourusername/MyChain.git

# 5. 推送到 GitHub
git push -u origin master
```

## 🌿 分支策略

### Main 分支
- 稳定的生产代码
- 只接受经过测试的合并

### Feature 分支
```bash
# 创建功能分支
git checkout -b feature/utxo-model
git checkout -b feature/rest-api
git checkout -b feature/merkle-tree

# 完成后合并回 main
git checkout main
git merge feature/utxo-model
```

### Bugfix 分支
```bash
# 创建修复分支
git checkout -b bugfix/hash-calculation

# 完成后合并回 main
git checkout main
git merge bugfix/hash-calculation
```

## 🔄 常见场景

### 撤销更改
```bash
# 撤销工作区的更改（未添加到暂存区）
git checkout -- filename

# 撤销暂存区的更改（已 add，未 commit）
git reset HEAD filename

# 撤销最后一次提交（保留更改）
git reset --soft HEAD~1

# 撤销最后一次提交（丢弃更改）
git reset --hard HEAD~1
```

### 修改提交信息
```bash
# 修改最后一次提交信息
git commit --amend -m "新的提交信息"

# 修改最后一次提交（添加遗漏的文件）
git add forgotten_file
git commit --amend --no-edit
```

### 查看历史
```bash
# 查看某个文件的修改历史
git log -- filename

# 查看某次提交的详细信息
git show commit-hash

# 查看谁修改了某一行
git blame filename
```

## 🚫 .gitignore 说明

已配置忽略：
- `target/` - Maven 编译输出
- `*.class` - Java 编译文件
- `.idea/`, `*.iml` - IntelliJ IDEA 配置
- `.vscode/` - VS Code 配置
- `*.log` - 日志文件
- 操作系统临时文件

## 📝 提交前检查清单

- [ ] 代码可以编译：`mvnd compile`
- [ ] 代码可以运行：`mvnd exec:java`
- [ ] 没有提交敏感信息（密钥、密码等）
- [ ] 提交信息清晰明确
- [ ] 相关文档已更新
- [ ] .gitignore 配置正确

## 🔗 GitHub 操作

### 创建仓库
1. 登录 GitHub
2. 点击 "New repository"
3. 填写仓库名称：MyChain
4. 选择 Public 或 Private
5. 不要初始化 README（我们已经有了）
6. 点击 "Create repository"

### 推送到 GitHub
```bash
git remote add origin https://github.com/yourusername/MyChain.git
git branch -M main
git push -u origin main
```

### 克隆仓库
```bash
git clone https://github.com/yourusername/MyChain.git
cd MyChain
mvnd compile exec:java
```

## 🎓 学习资源

- [Pro Git 书籍（免费）](https://git-scm.com/book/zh/v2)
- [GitHub 官方文档](https://docs.github.com/cn)
- [Git 可视化学习](https://learngitbranching.js.org/?locale=zh_CN)

## 💡 最佳实践

1. **频繁提交** - 小步快跑，每个功能点提交一次
2. **清晰的提交信息** - 让别人（和未来的自己）理解你做了什么
3. **使用分支** - 不要直接在 main 分支上开发
4. **定期推送** - 避免丢失工作
5. **代码审查** - 合并前检查代码质量

## 🆘 遇到问题？

### 忘记添加 .gitignore
```bash
# 删除已跟踪的文件
git rm -r --cached target/
git commit -m "Remove target directory from tracking"
```

### 推送被拒绝
```bash
# 先拉取远程更改
git pull origin main --rebase
git push origin main
```

### 合并冲突
```bash
# 1. 查看冲突文件
git status

# 2. 手动编辑冲突文件
# 3. 标记为已解决
git add conflicted_file

# 4. 完成合并
git commit
```

---

**Happy Coding! 🚀**
