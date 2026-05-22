// 削除確認ダイアログ
document.addEventListener('DOMContentLoaded', () => {
  document.querySelectorAll('.delete-form').forEach(form => {
    form.addEventListener('submit', e => {
      if (!confirm('このアイテムを削除しますか？')) {
        e.preventDefault();
      }
    });
  });
});