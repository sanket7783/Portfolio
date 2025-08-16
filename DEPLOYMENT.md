# 🚀 GitHub Pages Deployment Guide

This guide will walk you through deploying your React portfolio to GitHub Pages.

## 📋 Prerequisites

- GitHub account
- Git installed on your computer
- Node.js and npm installed

## 🔧 Step-by-Step Deployment

### Step 1: Create GitHub Repository

1. **Go to GitHub** and create a new repository
   - Repository name: `portfolio` (or your preferred name)
   - Make it public
   - Don't initialize with README (we'll push our existing code)

### Step 2: Initialize Git and Push Code

```bash
# Navigate to your project directory
cd portfolio

# Initialize git repository
git init

# Add all files
git add .

# Create initial commit
git commit -m "Initial commit: Portfolio website"

# Add GitHub repository as remote
git remote add origin https://github.com/YOUR_USERNAME/portfolio.git

# Push to GitHub
git branch -M main
git push -u origin main
```

### Step 3: Update Homepage URL

**Important**: Update the homepage URL in `frontend/package.json`:

```json
{
  "homepage": "https://YOUR_USERNAME.github.io/portfolio"
}
```

Replace `YOUR_USERNAME` with your actual GitHub username.

### Step 4: Install Dependencies

```bash
# Navigate to frontend directory
cd frontend

# Install dependencies
npm install

# Install gh-pages package
npm install --save-dev gh-pages
```

### Step 5: Build and Deploy

```bash
# Build the project
npm run build

# Deploy to GitHub Pages
npm run deploy
```

### Step 6: Configure GitHub Pages

1. **Go to your repository** on GitHub
2. **Click Settings** tab
3. **Scroll down to "Pages"** section
4. **Under "Source"**, select **"Deploy from a branch"**
5. **Select branch**: `gh-pages`
6. **Select folder**: `/ (root)`
7. **Click Save**

### Step 7: Wait for Deployment

- GitHub Pages will take a few minutes to deploy your site
- You can check the deployment status in the **Actions** tab
- Your site will be available at: `https://YOUR_USERNAME.github.io/portfolio`

## 🔄 Updating Your Site

Whenever you make changes to your portfolio:

```bash
# Make your changes
# Commit them
git add .
git commit -m "Update portfolio content"
git push

# Deploy the updated site
cd frontend
npm run deploy
```

## 🛠️ Troubleshooting

### Common Issues:

1. **404 Error on GitHub Pages**
   - Make sure the homepage URL in `package.json` is correct
   - Ensure the repository is public
   - Check that gh-pages branch was created

2. **Build Errors**
   - Run `npm install` to ensure all dependencies are installed
   - Check for any TypeScript or linting errors
   - Make sure all import paths are correct

3. **Styling Issues**
   - Ensure Tailwind CSS is properly configured
   - Check that all CSS files are being imported

4. **Images Not Loading**
   - Use relative paths for images
   - Make sure images are in the `public` folder
   - Update image paths to work with the base URL

### Debugging Steps:

```bash
# Check if build works locally
npm run build

# Test the build locally
npx serve -s build

# Check for any console errors
# Open browser dev tools and look for errors
```

## 📱 Custom Domain (Optional)

To use a custom domain:

1. **Add a CNAME file** in the `public` folder:
   ```
   yourdomain.com
   ```

2. **Update package.json**:
   ```json
   {
     "homepage": "https://yourdomain.com"
   }
   ```

3. **Configure DNS** with your domain provider:
   - Add CNAME record pointing to `YOUR_USERNAME.github.io`

4. **Update GitHub Pages settings**:
   - Go to repository Settings > Pages
   - Add your custom domain

## 🎯 SEO Optimization

### Update Meta Tags

Edit `frontend/public/index.html`:

```html
<meta name="description" content="Sanket Hambir - Senior Associate (Java) Portfolio. Dedicated Software Developer with expertise in Spring Boot, Java, and microservices.">
<meta name="keywords" content="Sanket Hambir, Java Developer, Spring Boot, Portfolio, Software Engineer">
<meta name="author" content="Sanket Hambir">
<meta property="og:title" content="Sanket Hambir - Portfolio">
<meta property="og:description" content="Senior Associate (Java) Portfolio showcasing projects and skills">
<meta property="og:type" content="website">
<meta property="og:url" content="https://YOUR_USERNAME.github.io/portfolio">
```

### Add Google Analytics (Optional)

1. **Get Google Analytics tracking ID**
2. **Add to index.html**:
   ```html
   <!-- Google Analytics -->
   <script async src="https://www.googletagmanager.com/gtag/js?id=GA_TRACKING_ID"></script>
   <script>
     window.dataLayer = window.dataLayer || [];
     function gtag(){dataLayer.push(arguments);}
     gtag('js', new Date());
     gtag('config', 'GA_TRACKING_ID');
   </script>
   ```

## 🔒 Security Considerations

1. **Don't commit sensitive information** like API keys
2. **Use environment variables** for any configuration
3. **Keep dependencies updated** regularly
4. **Use HTTPS** (GitHub Pages provides this automatically)

## 📊 Performance Optimization

1. **Optimize images** before adding to the project
2. **Use lazy loading** for images and components
3. **Minimize bundle size** by removing unused dependencies
4. **Enable gzip compression** (handled by GitHub Pages)

## 🎉 Success!

Your portfolio should now be live at:
`https://YOUR_USERNAME.github.io/portfolio`

### Next Steps:

1. **Test all functionality** on the live site
2. **Share your portfolio** with potential employers
3. **Keep it updated** with new projects and skills
4. **Monitor analytics** to see visitor engagement

## 📞 Support

If you encounter any issues:

1. **Check GitHub Pages documentation**
2. **Review the Actions tab** for build logs
3. **Test locally** before deploying
4. **Check browser console** for errors

---

**Happy Deploying! 🚀** 