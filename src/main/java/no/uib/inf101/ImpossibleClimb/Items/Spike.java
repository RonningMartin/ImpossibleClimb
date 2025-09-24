package no.uib.inf101.ImpossibleClimb.Items;

import no.uib.inf101.ImpossibleClimb.Inf101Graphics;

public class Spike extends gameItem{
  

  public Spike() {

    name = "spike";

    image = Inf101Graphics.loadImageFromResources("/Items/spike.png");

    collision = true; 
  }
}
