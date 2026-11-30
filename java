function setup() {
  createCanvas(400, 400);
  background("pink");
  // move the origin to the center of the canvas
  translate(width/2, height/2);
  // draw a circle in the middle
  circle(0, 0, 200); 
  
  fill("black");
  circle(40,0,30)
  
    fill("black");
  circle(-40,0,30)
  
    fill("red");
  arc(-5, 65, -45, 45,126, 60, CHORD);
}