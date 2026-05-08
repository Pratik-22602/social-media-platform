export const formatDateTime = (iso) => {
  if (!iso) return '-';
  return new Date(iso).toLocaleString();
};
