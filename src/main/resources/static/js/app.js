const $ = id => document.getElementById(id);

async function api(url, options={}) {
  const r = await fetch(url, {headers:{'Content-Type':'application/json'}, ...options});
  return r.json();
}

function showPage(id){
  document.querySelectorAll('.page').forEach(p=>p.classList.remove('active-page'));
  $(id).classList.add('active-page');
  document.querySelectorAll('.nav').forEach(n=>n.classList.toggle('active', n.dataset.target===id));
  const titles={overview:'Your learning path',profile:'Learner profile',roadmap:'My personalized roadmap',assistant:'AI learning assistant'};
  $('pageTitle').textContent=titles[id];
  if(id==='roadmap') loadRoadmap();
  if(id==='overview') loadRecommendations();
}
document.querySelectorAll('.nav').forEach(n=>n.addEventListener('click',()=>showPage(n.dataset.target)));

async function loadProfile(){
  const p=await api('/api/profile');
  $('name').value=p.name||'';
  $('level').value=p.level||'Intermediate';
  $('goal').value=p.goal||'';
  $('hours').value=p.weeklyHours||8;
  $('interests').value=(p.interests||[]).join(', ');
  $('completed').value=(p.completedCourses||[]).join(', ');
  $('userName').textContent=p.name||'Learner';
  $('avatar').textContent=(p.name||'L').charAt(0).toUpperCase();
  $('progressStat').textContent=(p.progress||0)+'%';
  $('progressBar').style.width=(p.progress||0)+'%';
  $('hoursStat').textContent=(p.weeklyHours||0)+'h';
}
async function loadRecommendations(){
  const list=await api('/api/recommendations');
  $('recommendations').innerHTML=list.map(r=>`
    <article class="card">
      <div class="card-top"><span class="type">${r.type} · ${r.level}</span><span class="score">${r.match}% match</span></div>
      <h4>${r.title}</h4>
      <p>${r.reason}</p>
      <div class="chips"><span class="chip">${r.durationWeeks} weeks</span>${(r.prerequisites||[]).map(x=>`<span class="chip">Prereq: ${x}</span>`).join('')}</div>
    </article>`).join('');
}
async function loadRoadmap(){
  const list=await api('/api/recommendations');
  $('roadmapList').innerHTML=list.map((r,i)=>`
    <div class="road-item">
      <div class="type">STEP ${i+1} · ${r.type}</div>
      <h4>${r.title}</h4>
      <div class="meta"><span>${r.level}</span><span>${r.durationWeeks} weeks</span><span>${r.match}% match</span></div>
      <p>${r.reason}</p>
      <div class="milestone">Milestone: ${r.milestone}</div>
    </div>`).join('');
}
async function saveProfile(){
  const p={
    name:$('name').value.trim()||'Learner',
    level:$('level').value,
    goal:$('goal').value.trim(),
    weeklyHours:Number($('hours').value)||8,
    interests:$('interests').value.split(',').map(x=>x.trim()).filter(Boolean),
    completedCourses:$('completed').value.split(',').map(x=>x.trim()).filter(Boolean),
    progress:35
  };
  await api('/api/profile',{method:'PUT',body:JSON.stringify(p)});
  await loadProfile(); await loadRecommendations();
  $('saveMsg').textContent='✓ Profile updated — your recommendations have been regenerated.';
}
function addMsg(text, cls){const d=document.createElement('div');d.className='msg '+cls;d.textContent=text;$('chatMessages').appendChild(d);$('chatMessages').scrollTop=$('chatMessages').scrollHeight;}
function ask(q){$('question').value=q;sendChat();}
async function sendChat(){
  const q=$('question').value.trim(); if(!q)return;
  addMsg(q,'me'); $('question').value='';
  const out=await api('/api/chat',{method:'POST',body:JSON.stringify({question:q})});
  addMsg(out.reply,'bot');
}
$('question').addEventListener('keydown',e=>{if(e.key==='Enter')sendChat();});
loadProfile().then(loadRecommendations);
