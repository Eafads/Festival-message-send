<template>
  <div class="bg-white shadow rounded-lg overflow-hidden">
    <div v-if="hasHeader" class="px-4 py-5 sm:px-6 border-b border-gray-200">
      <h3 class="text-lg leading-6 font-medium text-gray-900">
        <slot name="header"></slot>
      </h3>
    </div>
    <div class="px-4 py-5 sm:p-6">
      <slot></slot>
    </div>
    <div v-if="hasFooter" class="px-4 py-4 sm:px-6 border-t border-gray-200">
      <slot name="footer"></slot>
    </div>
  </div>
</template>

<script setup lang="ts">
interface Props {
  hasHeader?: boolean
  hasFooter?: boolean
}

withDefaults(defineProps<Props>(), {
  hasHeader: false,
  hasFooter: false
})
</script>