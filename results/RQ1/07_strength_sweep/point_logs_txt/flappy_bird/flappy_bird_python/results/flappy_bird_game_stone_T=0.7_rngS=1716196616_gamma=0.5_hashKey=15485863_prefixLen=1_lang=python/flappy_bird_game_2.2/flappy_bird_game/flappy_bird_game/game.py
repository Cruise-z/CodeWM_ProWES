"""Game orchestration module for Flappy Bird."""

from typing import List, Dict, Any
from .bird import Bird
from .pipe import Pipe
from .collision import bird_hits_boundary, bird_hits_pipe


class Game:
    """Orchestrates the Flappy Bird game state and logic.
    
    This class manages the game's core mechanics including:
    - Bird physics and controls
    - Pipe generation and movement
    - Collision detection
    - Scoring system
    - Game state management
    """
    
    def __init__(self, world_width: int, world_height: int, 
                 gravity: float = 0.5, pipe_speed: float = 3.0,
                 bird_x: float = 100, bird_y: float = 300,
                 bird_width: int = 34, bird_height: int = 24,
                 end_when_no_pipes: bool = True):
        """Initialize the game with given parameters.
        
        Args:
            world_width: Width of the game world
            world_height: Height of the game world
            gravity: Acceleration due to gravity
            pipe_speed: Horizontal speed of pipes
            bird_x: Initial horizontal position of the bird
            bird_y: Initial vertical position of the bird
            bird_width: Width of the bird
            bird_height: Height of the bird
            end_when_no_pipes: Whether game ends when no pipes remain
        """
        self.world_width = world_width
        self.world_height = world_height
        self.gravity = gravity
        self.pipe_speed = pipe_speed
        self.bird = Bird(
            x=bird_x,
            y=bird_y,
            width=bird_width,
            height=bird_height,
            gravity=gravity
        )
        self.pipes: List[Pipe] = []
        self.score = 0
        self.state = 'running'
        self.end_when_no_pipes = end_when_no_pipes
    
    def flap(self) -> None:
        """Make the bird flap, applying upward impulse."""
        if self.state == 'running':
            self.bird.flap()
    
    def step(self) -> None:
        """Advance the game by one time step.
        
        This method handles:
        - Applying gravity to the bird
        - Updating bird position
        - Moving pipes
        - Checking collisions
        - Updating score
        - Managing game state
        """
        if self.state != 'running':
            return
        
        # Apply gravity to bird
        self.bird.apply_gravity(self.gravity)
        
        # Update bird position
        self.bird.update_position()
        
        # Move pipes
        for pipe in self.pipes:
            pipe.move(self.pipe_speed)
        
        # Check boundary collision
        if bird_hits_boundary(self.bird, self.world_height):
            self.state = 'game_over'
            self.bird.collided = True
            return
        
        # Check pipe collisions
        for pipe in self.pipes:
            if not pipe.active:
                continue
                
            if bird_hits_pipe(self.bird, pipe, self.world_height):
                self.state = 'game_over'
                self.bird.collided = True
                return
        
        # Handle scoring and pipe removal
        # Process pipes from left to right
        for pipe in self.pipes:
            if not pipe.active:
                continue
                
            # Check if bird passed the pipe
            if not pipe.scored and pipe.x + pipe.width < self.bird.x:
                pipe.scored = True
                self.score += 1
            
            # Remove pipes that have moved off-screen
            if pipe.x + pipe.width < 0:
                pipe.active = False
        
        # Remove inactive pipes
        self.pipes = [pipe for pipe in self.pipes if pipe.active]
        
        # Check if game should complete due to no pipes
        if self.end_when_no_pipes and not self.pipes:
            self.state = 'completed'
    
    def add_pipe(self, x: float, width: int, gap_y: float, gap_size: int) -> Pipe:
        """Add a new pipe to the game.
        
        Args:
            x: Horizontal position of the pipe
            width: Width of the pipe
            gap_y: Vertical center of the gap
            gap_size: Height of the gap
            
        Returns:
            The newly created Pipe object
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
        self.state = 'running'
    
    def get_state(self) -> Dict[str, Any]:
        """Get the current game state as a dictionary.
        
        Returns:
            Dictionary containing:
            - bird: Dictionary with bird's x, y, and vy
            - pipes: List of dictionaries with pipe properties
            - score: Current score
            - state: Current game state ('running', 'game_over', 'completed')
        """
        # Prepare bird data
        bird_data = {
            'x': self.bird.x,
            'y': self.bird.y,
            'vy': self.bird.vy
        }
        
        # Prepare pipes data
        pipes_data = []
        for pipe in self.pipes:
            pipes_data.append({
                'x': pipe.x,
                'width': pipe.width,
                'gap_y': pipe.gap_y,
                'gap_size': pipe.gap_size,
                'active': pipe.active,
                'scored': pipe.scored
            })
        
        # Return full state
        return {
            'bird': bird_data,
            'pipes': pipes_data,
            'score': self.score,
            'state': self.state
        }