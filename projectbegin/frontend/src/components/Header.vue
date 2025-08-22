<template>
  <header class="bg-white shadow">
    <div class="max-w-7xl mx-auto py-6 px-4 sm:px-6 lg:px-8">
      <h1 class="text-3xl font-bold text-gray-900">
        <slot name="title"></slot>
      </h1>
      <p class="mt-2 text-gray-600">
        <slot name="subtitle"></slot>
      </p>
    </div>
  </header>
</template>

<script setup lang="ts">
</script>