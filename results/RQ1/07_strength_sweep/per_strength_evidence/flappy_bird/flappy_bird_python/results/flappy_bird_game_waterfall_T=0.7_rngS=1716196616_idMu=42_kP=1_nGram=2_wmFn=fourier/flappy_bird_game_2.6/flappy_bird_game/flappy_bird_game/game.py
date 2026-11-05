"""Game orchestration module for the Flappy Bird implementation."""

from typing import Dict, List
from .bird import Bird
from .pipe import Pipe
from .collision import bird_hits_boundary, bird_hits_pipe


class Game:
    """Orchestrates the Flappy Bird game state and logic."""

    def __init__(self, world_width: int, world_height: int, gravity: float, pipe_speed: float, 
                 end_when_no_pipes: bool = True):
        """Initialize the game with world dimensions and physics parameters.
        
        Args:
            world_width: Width of the game world
            world_height: Height of the game world
            gravity: Acceleration applied to bird per step
            pipe_speed: Speed at which pipes move leftward
            end_when_no_pipes: Whether game ends when no active pipes remain
        """
        self.world_width = world_width
        self.world_height = world_height
        self.gravity = gravity
        self.pipe_speed = pipe_speed
        self.end_when_no_pipes = end_when_no_pipes
        
        # Initialize bird at default position
        self.bird = Bird(x=100, y=300, width=30, height=20)
        
        # Initialize empty pipes list
        self.pipes: List[Pipe] = []
        
        # Game state tracking
        self.score = 0
        self.state = 'running'  # 'running', 'game_over', 'completed'

    def flap(self) -> None:
        """Make the bird flap if it's alive and not collided."""
        if self.state == 'running':
            self.bird.flap()

    def step(self) -> None:
        """Advance the game by one step.
        
        Applies physics, moves pipes, checks collisions, and updates score.
        """
        if self.state != 'running':
            return
            
        # Apply gravity to bird
        self.bird.apply_gravity(self.gravity)
        
        # Update bird position
        self.bird.update_position()
        
        # Check if bird hits boundaries
        if bird_hits_boundary(self.bird, self.world_height):
            self.state = 'game_over'
            self.bird.collided = True
            return
            
        # Move all pipes
        for pipe in self.pipes:
            pipe.move(-self.pipe_speed)
            
        # Check collisions with pipes
        for pipe in self.pipes:
            if pipe.active and bird_hits_pipe(self.bird, pipe, self.world_height):
                self.state = 'game_over'
                self.bird.collided = True
                return
                
        # Check scoring - for each active pipe, if bird passed its trailing edge
        # and it hasn't been scored yet
        for pipe in self.pipes:
            if (pipe.active and not pipe.scored and 
                pipe.x + pipe.width < self.bird.x):
                self.score += 1
                pipe.scored = True
                
        # Remove pipes that are off-screen and deactivate them
        # (only when we're not checking for no pipes ending)
        if self.end_when_no_pipes:
            # Mark pipes as inactive when they go off-screen
            for pipe in self.pipes:
                if pipe.x + pipe.width < 0:
                    pipe.active = False
                    
            # Check if all pipes are inactive and no pipes remain
            if all(not pipe.active for pipe in self.pipes) and len(self.pipes) > 0:
                self.state = 'completed'
                
    def add_pipe(self, x: float, width: int, gap_y: float, gap_size: int) -> Pipe:
        """Add a new pipe to the game.
        
        Args:
            x: Pipe x position
            width: Pipe width
            gap_y: Y coordinate of the top of the gap
            gap_size: Height of the gap
            
        Returns:
            The newly created Pipe object
        """
        new_pipe = Pipe(x=x, width=width, gap_y=gap_y, gap_size=gap_size)
        self.pipes.append(new_pipe)
        return new_pipe

    def reset(self) -> None:
        """Reset the game to its initial state."""
        # Reset bird to initial position
        self.bird.reset(x=100, y=300)
        
        # Clear pipes
        self.pipes.clear()
        
        # Reset game state
        self.score = 0
        self.state = 'running'

    def get_state(self) -> Dict:
        """Get a dictionary representation of the current game state.
        
        Returns:
            Dictionary containing game state information
        """
        # Prepare pipes data
        pipes_data = []
        for pipe in self.pipes:
            pipes_data.append({
                'x': pipe.x,
                'width': pipe.width,
                'gap_y': pipe.gap_y,
                'gap_size': pipe.gap_size
            })
            
        return {
            'score': self.score,
            'bird': {
                'x': self.bird.x,
                'y': self.bird.y,
                'vy': self.bird.vy
            },
            'pipes': pipes_data,
            'state': self.state
        }