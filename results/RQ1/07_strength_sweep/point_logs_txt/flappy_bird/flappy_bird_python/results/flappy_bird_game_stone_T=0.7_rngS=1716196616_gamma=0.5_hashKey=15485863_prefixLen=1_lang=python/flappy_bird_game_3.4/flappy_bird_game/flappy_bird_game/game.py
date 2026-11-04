"""Game orchestration module for the Flappy Bird game."""

from typing import List, Dict, Any
from flappy_bird_game.bird import Bird
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.collision import bird_hits_boundary, bird_hits_pipe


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
            pipe_speed: Horizontal speed of pipes
            end_when_no_pipes: Whether to end game when no pipes remain
        """
        self.world_width: int = world_width
        self.world_height: int = world_height
        self.gravity: float = gravity
        self.pipe_speed: float = pipe_speed
        self.bird: Bird = Bird(
            x=100,
            y=300,
            width=30,
            height=20
        )
        self.pipes: List[Pipe] = []
        self.score: int = 0
        self.state: str = "running"  # 'running', 'game_over', 'completed'
        self.end_when_no_pipes: bool = end_when_no_pipes
        
    def step(self) -> None:
        """
        Advance the game by one time step.
        
        Applies gravity, updates bird position, moves pipes,
        checks for collisions, and handles scoring.
        """
        if self.state != "running":
            return
            
        # Apply gravity to bird
        self.bird.apply_gravity(self.gravity)
        
        # Update bird position
        self.bird.update_position()
        
        # Move pipes
        for pipe in self.pipes:
            pipe.move(-self.pipe_speed)
            
        # Check boundary collision
        if bird_hits_boundary(self.bird, self.world_height):
            self.state = "game_over"
            self.bird.collided = True
            return
            
        # Check pipe collisions
        for pipe in self.pipes:
            if not pipe.active:
                continue
                
            if bird_hits_pipe(self.bird, pipe, self.world_height):
                self.state = "game_over"
                self.bird.collided = True
                return
                
            # Scoring: check if bird passed the pipe
            if not pipe.scored and self.bird.x > pipe.x + pipe.width:
                self.score += 1
                pipe.scored = True
                
        # Remove inactive pipes and check for game completion
        self.pipes = [pipe for pipe in self.pipes if pipe.active]
        if self.end_when_no_pipes and not self.pipes:
            self.state = "completed"
            
    def flap(self) -> None:
        """
        Make the bird flap.
        
        Applies an upward impulse to the bird's vertical velocity.
        """
        if self.state == "running":
            self.bird.flap()
            
    def add_pipe(self, x: float, width: int, gap_y: float, gap_size: int) -> Pipe:
        """
        Add a new pipe to the game.
        
        Args:
            x: Horizontal position of the pipe
            width: Width of the pipe
            gap_y: Vertical center position of the gap
            gap_size: Height of the gap between pipes
            
        Returns:
            The newly created Pipe instance
        """
        pipe = Pipe(x=x, width=width, gap_y=gap_y, gap_size=gap_size)
        self.pipes.append(pipe)
        return pipe
        
    def reset(self) -> None:
        """Reset the game to its initial state."""
        # Reset bird
        self.bird.reset(x=100, y=300)
        
        # Clear pipes
        self.pipes.clear()
        
        # Reset score and state
        self.score = 0
        self.state = "running"
        
    def get_state(self) -> Dict[str, Any]:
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
                "gap_size": pipe.gap_size
            })
            
        return {
            "bird_x": self.bird.x,
            "bird_y": self.bird.y,
            "bird_velocity": self.bird.vy,
            "pipes": pipes_data,
            "score": self.score,
            "game_over": self.state == "game_over",
            "completed": self.state == "completed"
        }