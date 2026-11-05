"""Game orchestration for the Flappy Bird implementation."""

from typing import List, Dict, Tuple
from .bird import Bird
from .pipe import Pipe
from .collision import bird_hits_boundary, bird_hits_pipe


class Game:
    """Orchestrates the Flappy Bird game mechanics.
    
    This class manages the game state, bird physics, pipe movement,
    collision detection, scoring, and game progression.
    """
    
    def __init__(self, world_width: int, world_height: int, 
                 gravity: float = 0.5, pipe_speed: float = 3.0):
        """Initialize a new Game instance.
        
        Args:
            world_width: Width of the game world
            world_height: Height of the game world
            gravity: Acceleration due to gravity
            pipe_speed: Horizontal speed of pipes
        """
        self.world_width = world_width
        self.world_height = world_height
        self.gravity = gravity
        self.pipe_speed = pipe_speed
        
        # Initialize bird at starting position
        self.bird = Bird(
            x=100.0,
            y=300.0,
            width=30,
            height=30,
            flap_impulse=8.0,
            gravity=gravity
        )
        
        # Initialize empty list of pipes
        self.pipes: List[Pipe] = []
        
        # Game state tracking
        self.score = 0
        self.state = 'running'  # 'running', 'game_over', 'completed'
        self.end_when_no_pipes = False
        
    def flap(self) -> None:
        """Make the bird flap."""
        if self.state == 'running':
            self.bird.flap()
            
    def step(self) -> None:
        """Advance the game by one time step."""
        if self.state != 'running':
            return
            
        # Apply gravity to bird
        self.bird.apply_gravity(self.gravity)
        
        # Update bird position
        self.bird.update_position()
        
        # Move pipes
        for pipe in self.pipes:
            pipe.move(-self.pipe_speed)
            
        # Check for boundary collisions
        if bird_hits_boundary(self.bird, self.world_height):
            self._set_game_over()
            return
            
        # Check for pipe collisions
        for pipe in self.pipes:
            if pipe.active and bird_hits_pipe(self.bird, pipe, self.world_height):
                self._set_game_over()
                return
                
        # Handle scoring when bird passes pipes
        for pipe in self.pipes:
            if pipe.active and not pipe.scored:
                # Check if bird passed the pipe (bird's x is greater than pipe's right edge)
                if self.bird.x > pipe.x + pipe.width:
                    self.score += 1
                    pipe.scored = True
                    
        # Deactivate pipes that have moved off-screen
        active_pipes = []
        for pipe in self.pipes:
            if pipe.x + pipe.width > 0:
                active_pipes.append(pipe)
            else:
                pipe.active = False
                
        self.pipes = active_pipes
        
        # Check for game completion (when no active pipes and end condition is set)
        if self.end_when_no_pipes and len(self.pipes) == 0:
            self.state = 'completed'
            
    def add_pipe(self, x: float, width: int, gap_y: float, gap_size: int) -> Pipe:
        """Add a new pipe to the game.
        
        Args:
            x: Horizontal position of the pipe
            width: Width of the pipe
            gap_y: Vertical position of the gap (top of the gap)
            gap_size: Height of the gap
            
        Returns:
            The newly created Pipe object
        """
        pipe = Pipe(x=x, width=width, gap_y=gap_y, gap_size=gap_size)
        self.pipes.append(pipe)
        return pipe
        
    def reset(self) -> None:
        """Reset the game to its initial state."""
        # Reset bird to initial state
        self.bird.reset(x=100.0, y=300.0)
        
        # Clear pipes
        self.pipes.clear()
        
        # Reset game state
        self.score = 0
        self.state = 'running'
        
    def get_state(self) -> Dict:
        """Get current game state as a dictionary.
        
        Returns:
            Dictionary containing game state information
        """
        # Prepare pipe data for serialization
        pipe_data = []
        for pipe in self.pipes:
            pipe_data.append({
                'x': pipe.x,
                'width': pipe.width,
                'gap_y': pipe.gap_y,
                'gap_size': pipe.gap_size,
                'active': pipe.active,
                'scored': pipe.scored
            })
            
        return {
            'score': self.score,
            'state': self.state,
            'bird_x': self.bird.x,
            'bird_y': self.bird.y,
            'bird_velocity': self.bird.vy,
            'pipes': pipe_data
        }
        
    def _set_game_over(self) -> None:
        """Internal method to set game over state."""
        self.state = 'game_over'
        self.bird.collided = True