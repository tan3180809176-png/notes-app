<template>
  <el-container>
    <el-header class="header">
      <span class="logo">智能笔记库</span>
    </el-header>
    <el-main>
      <router-view />
    </el-main>
  </el-container>
</template>

<style>
body {
  margin: 0;
}
.header {
  display: flex;
  align-items: center;
  border-bottom: 1px solid #ebeef5;
}
.logo {
  font-size: 18px;
  font-weight: 600;
}
</style>