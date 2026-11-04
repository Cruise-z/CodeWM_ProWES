"""Game orchestration module for the Flappy Bird game."""

from typing import Dict, List
from .bird import Bird
from .pipe import Pipe
from .collision import bird_hits_boundary, bird_hits_pipe


class Game:
    """Orchestrates the Flappy Bird game mechanics."""
    
    def __init__(self, world_width: int, world_height: int, 
                 gravity: float = 0.5, pipe_speed: float = 2.0,
                 end_when_no_pipes: bool = False):
        """
        Initialize a new Game instance.
        
        Args:
            world_width: Width of the game world
            world_height: Height of the game world
            gravity: Acceleration due to gravity
            pipe_speed: Speed at which pipes move leftward
            end_when_no_pipes: Whether to end game when no pipes remain
        """
        self.world_width = world_width
        self.world_height = world_height
        self.gravity = gravity
        self.pipe_speed = pipe_speed
        self.end_when_no_pipes = end_when_no_pipes
        
        # Initialize the bird at the center of the screen
        self.bird = Bird(
            x=100,
            y=300,
            width=30,
            height=20,
            flap_impulse=8.0,
            gravity=gravity
        )
        
        # Initialize empty list of pipes
        self.pipes: List[Pipe] = []
        
        # Game state
        self.score = 0
        self.state = "running"  # 'running', 'game_over', 'completed'
        
    def flap(self) -> None:
        """Make the bird flap if it's alive and not collided."""
        if self.state == "running":
            self.bird.flap()
            
    def add_pipe(self, x: float, width: int, gap_y: float, gap_size: int) -> Pipe:
        """
        Add a new pipe to the game.
        
        Args:
            x: Horizontal position of the pipe
            width: Width of the pipe
            gap_y: Vertical center of the gap
            gap_size: Height of the gap
            
        Returns:
            The newly created Pipe instance
        """
        pipe = Pipe(x=x, width=width, gap_y=gap_y, gap_size=gap_size)
        self.pipes.append(pipe)
        return pipe
        
    def step(self) -> None:
        """Advance the game by one time step."""
        # Early exit if game is over
        if self.state != "running":
            return
            
        # Apply gravity to the bird
        self.bird.apply_gravity(self.gravity)
        
        # Update bird position
        self.bird.update_position()
        
        # Move all pipes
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
                return
                
            # Scoring: check if bird passed the pipe
            if not pipe.scored and self.bird.x > pipe.x + pipe.width:
                self.score += 1
                pipe.scored = True
                
        # Mark inactive pipes (off-screen)
        for pipe in self.pipes:
            if pipe.x + pipe.width < 0:
                pipe.active = False
                
        # Check if game should complete due to no active pipes
        if self.end_when_no_pipes and not any(pipe.active for pipe in self.pipes):
            self.state = "completed"
            
    def reset(self) -> None:
        """Reset the game to its initial state."""
        # Reset bird
        self.bird.reset(x=100, y=300)
        
        # Clear pipes
        self.pipes.clear()
        
        # Reset score and state
        self.score = 0
        self.state = "running"
        
    def get_state(self) -> Dict:
        """
        Get a dictionary representation of the current game state.
        
        Returns:
            Dictionary containing game state information
        """
        # Prepare pipe data
        pipes_data = []
        for pipe in self.pipes:
            pipes_data.append({
                "x": pipe.x,
                "width": pipe.width,
                "gap_y": pipe.gap_y,
                "gap_size": pipe.gap_size,
                "active": pipe.active,
                "scored": pipe.scored
            })
            
        return {
            "world_width": self.world_width,
            "world_height": self.world_height,
            "gravity": self.gravity,
            "pipe_speed": self.pipe_speed,
            "bird": {
                "x": self.bird.x,
                "y": self.bird.y,
                "vy": self.bird.vy,
                "alive": self.bird.alive,
                "collided": self.bird.collided
            },
            "pipes": pipes_data,
            "score": self.score,
            "game_over": self.state == "game_over",
            "completed": self.state == "completed"
        }