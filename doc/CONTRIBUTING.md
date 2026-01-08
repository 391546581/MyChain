# Contributing to MyChain

Thank you for your interest in contributing to MyChain! 🎉

## How to Contribute

### Reporting Bugs

If you find a bug, please create an issue with:
- Clear description of the problem
- Steps to reproduce
- Expected vs actual behavior
- Your environment (Java version, OS, etc.)

### Suggesting Features

We welcome feature suggestions! Please create an issue with:
- Clear description of the feature
- Use case and benefits
- Possible implementation approach

### Submitting Pull Requests

1. **Fork the repository**
2. **Create a feature branch**
   ```bash
   git checkout -b feature/your-feature-name
   ```
3. **Make your changes**
   - Follow existing code style
   - Add comments for complex logic
   - Update documentation if needed
4. **Test your changes**
   ```bash
   mvnd clean compile
   mvnd exec:java
   mvnd exec:java -Ptransaction
   ```
5. **Commit your changes**
   ```bash
   git commit -m "Add: your feature description"
   ```
6. **Push to your fork**
   ```bash
   git push origin feature/your-feature-name
   ```
7. **Create a Pull Request**

### Code Style

- Use Java 8 conventions
- Indent with 4 spaces
- Add JavaDoc comments for public methods
- Keep methods focused and small
- Use meaningful variable names

### Commit Message Guidelines

- Use present tense ("Add feature" not "Added feature")
- Use imperative mood ("Move cursor to..." not "Moves cursor to...")
- Limit first line to 72 characters
- Reference issues and pull requests

Examples:
```
Add: UTXO model implementation
Fix: Hash calculation in Block.java
Docs: Update README with new features
Refactor: Simplify transaction validation
```

### Documentation

- Update README.md if you add features
- Add comments to complex code
- Update BLOCKCHAIN_CONCEPTS.md for new concepts
- Keep documentation in sync with code

## Development Setup

```bash
# Clone your fork
git clone https://github.com/yourusername/MyChain.git
cd MyChain

# Add upstream remote
git remote add upstream https://github.com/originalowner/MyChain.git

# Create feature branch
git checkout -b feature/your-feature

# Make changes and test
mvnd compile exec:java

# Commit and push
git add .
git commit -m "Your message"
git push origin feature/your-feature
```

## Code of Conduct

- Be respectful and inclusive
- Welcome newcomers
- Focus on constructive feedback
- Help others learn

## Questions?

Feel free to open an issue for any questions!

Thank you for contributing! 🚀
