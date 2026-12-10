import {analyze} from './engine.js';
const el=id=>document.getElementById(id);
const original=el('original'),draft=el('draft'),protect=el('protect'),status=el('status'),results=el('results');
function save(){try{localStorage.setItem('bayan-v1',JSON.stringify({original:original.value,draft:draft.value,protect:protect.checked}));status.textContent='حُفظت المسودة محليًّا';}catch{status.textContent='تعذر الحفظ المحلي';}}
function render(){results.replaceChildren();const list=analyze(draft.value,protect.checked);if(!list.length)results.textContent='لا ملاحظات ضمن القواعد المتاحة.';for(const s of list){const a=document.createElement('article'),p=document.createElement('p'),b=document.createElement('button');p.textContent=s.from+' ← '+s.to+' — '+s.reason;b.textContent='قبول التصحيح';b.onclick=()=>{draft.value=draft.value.slice(0,s.start)+s.to+draft.value.slice(s.end);save();render();};a.append(p,b);results.append(a);}}
try{const s=JSON.parse(localStorage.getItem('bayan-v1')||'null');if(s){original.value=s.original||'';draft.value=s.draft||'';protect.checked=!!s.protect;}}catch{}
original.oninput=()=>{draft.value=original.value;results.replaceChildren();save();};protect.onchange=()=>{draft.value=original.value;results.replaceChildren();save();};
el('analyze').onclick=render;el('reset').onclick=()=>{draft.value=original.value;save();render();};
el('export').onclick=()=>{const url=URL.createObjectURL(new Blob([draft.value],{type:'text/plain;charset=utf-8'}));const a=document.createElement('a');a.href=url;a.download='bayan.txt';a.click();setTimeout(()=>URL.revokeObjectURL(url),1000);};
if('serviceWorker' in navigator)navigator.serviceWorker.register('./sw.js').catch(()=>{});
