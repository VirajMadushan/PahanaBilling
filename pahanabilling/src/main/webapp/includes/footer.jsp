

<footer class="site-footer">PahanaBilling © 2025</footer>
</body>
</html>

<script>
(function(){
  const groups = document.querySelectorAll('.reveal, .cards, .card');
  const io = new IntersectionObserver(es=>{
    es.forEach(e=>{ if(e.isIntersecting){ e.target.classList.add('in'); io.unobserve(e.target);} });
  }, {threshold:.08});
  groups.forEach(el=> io.observe(el));
})();
</script>
