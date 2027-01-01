// Kelompok 2, kelas E. Seluruh indeks dimulai dari nol.
// Generator java.util.Random(42).nextInt(37), termasuk penolakan bias modulo.
function buatData(){
  const m=25214903917n, mask=(1n<<48n)-1n
  let seed=42n^m
  return Array.from({length:10000},()=>{
    let x
    do{
      seed=(seed*m+11n)&mask
      x=Number(seed>>17n)
    }while(x-x%37+36>=2147483648)
    return 1990+x%37
  })
}

let banding=0
function tukar(a,i,j){
  const x=a[i]; a[i]=a[j]; a[j]=x
}
function quickSort(a,l=0,r=a.length-1){
  if(l>=r)return
  tukar(a,l,l+Math.floor((r-l)/2))
  const pivot=a[l]
  let lt=l,i=l+1,gt=r
  while(i<=gt){
    banding++
    if(a[i]<pivot)tukar(a,lt++,i++)
    else if(a[i]>pivot)tukar(a,i,gt--)
    else i++
  }
  quickSort(a,l,lt-1)
  quickSort(a,gt+1,r)
}
function bubbleSort(a){
  for(let end=a.length-1;end>0;end--){
    let berubah=false
    for(let i=0;i<end;i++){
      banding++
      if(a[i]>a[i+1]){
        tukar(a,i,i+1)
        berubah=true
      }
    }
    if(!berubah)break
  }
}
function linearSearch(a,t){
  for(let i=0;i<a.length;i++){
    banding++
    if(a[i]===t)return i
  }
  return -1
}
function fibonacciSearch(a,t){
  const n=a.length
  let f2=0,f1=1,f=1,offset=-1
  while(f<n){f2=f1;f1=f;f=f1+f2}
  while(f>1){
    const i=Math.min(offset+f2,n-1)
    banding++
    if(a[i]<t){offset=i;f=f1;f1=f2;f2=f-f1}
    else if(a[i]>t){f=f2;f1-=f2;f2=f-f1}
    else return i
  }
  if(f1===1 && offset+1<n){
    banding++
    if(a[offset+1]===t)return offset+1
  }
  return -1
}

// Pembentukan input, pemeriksaan, dan tampilan berada di luar interval waktu.
// Waktu browser dalam ms. Durasi kecil dibatasi resolusi performance.now().
function simulasi(n,urutan,t){
  const awal=buatData().slice(0,n), naik=awal.slice()
  quickSort(naik)
  if(urutan!=='Acak'){
    awal.splice(0,n,...naik)
    if(urutan==='Menurun')awal.reverse()
  }
  const hasil=[]
  function ukur(nama,fn,sort){
    const ulang=sort?5:10000
    let total=0,indeks
    for(let r=0;r<ulang;r++){
      const a=sort?awal.slice():naik
      banding=0
      const start=performance.now()
      indeks=fn(a)
      total+=performance.now()-start
      if(sort && a.some((v,i)=>v!==naik[i]))throw Error("Hasil urut berbeda")
    }
    if(!sort && (indeks===-1?naik.includes(t):naik[indeks]!==t))
      throw Error("Indeks tidak valid")
    hasil.push([nama,indeks,banding,total/ulang])
  }
  ukur("Quick Sort",quickSort,true)
  ukur("Bubble Sort",bubbleSort,true)
  ukur("Linear Search",a=>linearSearch(a,t),false)
  ukur("Fibonacci Search",a=>fibonacciSearch(a,t),false)
  return {awal,naik,hasil}
}

// Jalankan terpisah agar pengujian 10.000 data tidak mengunci tampilan.
if(typeof document==="undefined" && typeof self!=="undefined"){
  self.onmessage=e=>self.postMessage(simulasi(...e.data))
}

// Salinan pengukuran OpenJDK 27.0.1.1, Tabel 4.1 dan 4.2.
// Algoritma, ukuran, kondisi, tahun, indeks, waktu rata-rata ns, pemeriksaan.
const java=[
  ["Quick Sort",100,"Acak","","",3030,435],
  ["Bubble Sort",100,"Acak","","",2640,4884],
  ["Quick Sort",100,"Menaik","","",850,375],
  ["Bubble Sort",100,"Menaik","","",90,99],
  ["Quick Sort",100,"Menurun","","",830,371],
  ["Bubble Sort",100,"Menurun","","",6000,4949],
  ["Linear Search",100,"Awal",1990,0,56.24,1],
  ["Fibonacci Search",100,"Awal",1990,2,118.15,4],
  ["Linear Search",100,"Tengah",2010,46,154.66,47],
  ["Fibonacci Search",100,"Tengah",2010,46,95.05,5],
  ["Linear Search",100,"Akhir",2026,96,87.65,97],
  ["Fibonacci Search",100,"Akhir",2026,99,77.47,3],
  ["Linear Search",100,"Tidak ada",2027,-1,247.35,100],
  ["Fibonacci Search",100,"Tidak ada",2027,-1,84.94,10],
  ["Quick Sort",1000,"Acak","","",13670,6094],
  ["Bubble Sort",1000,"Acak","","",621950,498905],
  ["Quick Sort",1000,"Menaik","","",7720,4359],
  ["Bubble Sort",1000,"Menaik","","",390,999],
  ["Quick Sort",1000,"Menurun","","",8700,4333],
  ["Bubble Sort",1000,"Menurun","","",605080,499149],
  ["Linear Search",1000,"Awal",1990,0,22.31,1],
  ["Fibonacci Search",1000,"Awal",1990,12,30.64,5],
  ["Linear Search",1000,"Tengah",2010,495,147.72,496],
  ["Fibonacci Search",1000,"Tengah",2010,520,29.77,5],
  ["Linear Search",1000,"Akhir",2026,973,266.5,974],
  ["Fibonacci Search",1000,"Akhir",2026,986,34.94,2],
  ["Linear Search",1000,"Tidak ada",2027,-1,324.98,1000],
  ["Fibonacci Search",1000,"Tidak ada",2027,-1,42.68,15],
  ["Quick Sort",5000,"Acak","","",117160,31886],
  ["Bubble Sort",5000,"Acak","","",18200210,12469297],
  ["Quick Sort",5000,"Menaik","","",32330,21987],
  ["Bubble Sort",5000,"Menaik","","",1500,4999],
  ["Quick Sort",5000,"Menurun","","",31830,21981],
  ["Bubble Sort",5000,"Menurun","","",15746870,12488722],
  ["Linear Search",5000,"Awal",1990,0,66.02,1],
  ["Fibonacci Search",5000,"Awal",1990,54,43.84,5],
  ["Linear Search",5000,"Tengah",2008,2365,618.28,2366],
  ["Fibonacci Search",5000,"Tengah",2008,2439,32.31,7],
  ["Linear Search",5000,"Akhir",2026,4869,1345.33,4870],
  ["Fibonacci Search",5000,"Akhir",2026,4999,60.52,3],
  ["Linear Search",5000,"Tidak ada",2027,-1,1649.62,5000],
  ["Fibonacci Search",5000,"Tidak ada",2027,-1,62.88,18],
  ["Quick Sort",10000,"Acak","","",278160,60794],
  ["Bubble Sort",10000,"Acak","","",78820760,49938047],
  ["Quick Sort",10000,"Menaik","","",56590,44339],
  ["Bubble Sort",10000,"Menaik","","",3010,9999],
  ["Quick Sort",10000,"Menurun","","",57770,44339],
  ["Bubble Sort",10000,"Menurun","","",59794730,49958415],
  ["Linear Search",10000,"Awal",1990,0,18.07,1],
  ["Fibonacci Search",10000,"Awal",1990,232,30.66,4],
  ["Linear Search",10000,"Tengah",2008,4782,1692.91,4783],
  ["Fibonacci Search",10000,"Tengah",2008,4790,39.77,5],
  ["Linear Search",10000,"Akhir",2026,9721,3000.92,9722],
  ["Fibonacci Search",10000,"Akhir",2026,9958,36.04,5],
  ["Linear Search",10000,"Tidak ada",2027,-1,2848.04,10000],
  ["Fibonacci Search",10000,"Tidak ada",2027,-1,62.06,19]
]
