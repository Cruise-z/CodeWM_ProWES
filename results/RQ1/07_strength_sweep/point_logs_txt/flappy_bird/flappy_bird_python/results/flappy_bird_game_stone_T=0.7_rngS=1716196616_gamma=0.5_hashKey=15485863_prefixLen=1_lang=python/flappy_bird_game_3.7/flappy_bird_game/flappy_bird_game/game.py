"""Game orchestration module for the Flappy Bird game."""

from typing import List, Dict, Tuple
from flappy_bird_game.bird import Bird
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.collision import bird_hits_boundary, bird_hits_pipe


class Game:
    """Orchestrates the Flappy Bird game mechanics."""
    
    def __init__(self, world_width: int, world_height: int, 
                 gravity: float = 0.5, pipe_speed: float = 2.0):
        """
        Initialize a new Game instance.
        
        Args:
            world_width: Width of the game world
            world_height: Height of the game world
            gravity: Acceleration due to gravity
            pipe_speed: Speed at which pipes move horizontally
        """
        self.world_width = world_width
        self.world_height = world_height
        self.gravity = gravity
        self.pipe_speed = pipe_speed
        self.bird = Bird(
            x=100,
            y=300,
            width=30,
            height=20
        )
        self.pipes: List[Pipe] = []
        self.score = 0
        self.state = "running"
        self.end_when_no_pipes = False
        
    def flap(self) -> None:
        """Make the bird flap if it's alive."""
        if self.bird.alive:
            self.bird.flap()
            
    def add_pipe(self, x: float, width: int, gap_y: float, gap_size: int) -> Pipe:
        """
        Add a new pipe to the game.
        
        Args:
            x: Horizontal position of the pipe
            width: Width of the pipe
            gap_y: Vertical position of the center of the gap
            gap_size: Height of the gap between pipes
            
        Returns:
            The newly created Pipe instance
        """
        pipe = Pipe(x=x, width=width, gap_y=gap_y, gap_size=gap_size)
        self.pipes.append(pipe)
        return pipe
        
    def step(self) -> None:
        """Advance the game by one time step."""
        # Reset game state if already ended
        if self.state != "running":
            return
            
        # Apply gravity to bird
        self.bird.apply_gravity(self.gravity)
        
        # Update bird position
        self.bird.update_position()
        
        # Move pipes
        for pipe in self.pipes:
            pipe.move(-self.pipe_speed)
            
        # Check for boundary collision
        if bird_hits_boundary(self.bird, self.world_height):
            self.bird.collided = True
            self.state = "game_over"
            return
            
        # Check for pipe collisions
        for pipe in self.pipes:
            if not pipe.active:
                continue
                
            if bird_hits_pipe(self.bird, pipe, self.world_height):
                self.bird.collided = True
                self.state = "game_over"
                pipe.active = False
                return
                
            # Scoring when bird passes pipe
            if not pipe.scored and self.bird.x > pipe.x + pipe.width:
                pipe.scored = True
                self.score += 1
                
        # Check for game completion
        if self.end_when_no_pipes:
            active_pipes = [p for p in self.pipes if p.active]
            if not active_pipes:
                self.state = "completed"
                
    def reset(self) -> None:
        """Reset the game to its initial state."""
        # Reset bird
        self.bird.reset(x=100, y=300)
        
        # Clear pipes
        self.pipes.clear()
        
        # Reset game state
        self.score = 0
        self.state = "running"
        
    def get_state(self) -> Dict:
        """
        Get the current game state.
        
        Returns:
            Dictionary containing game state information
        """
        # Prepare pipe data
        pipe_data = []
        for pipe in self.pipes:
            pipe_data.append({
                "x": pipe.x,
                "width": pipe.width,
                "gap_y": pipe.gap_y,
                "gap_size": pipe.gap_size,
                "active": pipe.active,
                "scored": pipe.scored
            })
            
        return {
            "score": self.score,
            "game_over": self.state == "game_over",
            "completed": self.state == "completed",
            "bird": {
                "x": self.bird.x,
                "y": self.bird.y,
                "vx": self.bird.vx,
                "vy": self.bird.vy,
                "width": self.bird.width,
                "height": self.bird.height,
                "alive": self.bird.alive,
                "collided": self.bird.collided
            },
            "pipes": pipe_data
        }