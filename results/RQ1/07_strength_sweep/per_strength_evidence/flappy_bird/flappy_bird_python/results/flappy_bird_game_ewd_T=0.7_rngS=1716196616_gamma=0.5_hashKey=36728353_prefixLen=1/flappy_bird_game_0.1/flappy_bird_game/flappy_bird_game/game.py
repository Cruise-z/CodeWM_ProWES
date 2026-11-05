"""Game orchestration module for the Flappy Bird implementation."""

from typing import Dict, List
from .bird import Bird
from .pipe import Pipe
from .collision import (
    bird_hits_boundary,
    bird_hits_pipe
)


class Game:
    """Orchestrates the Flappy Bird game mechanics."""

    def __init__(self, world_width: int, world_height: int, 
                 gravity: float = 0.5, pipe_speed: float = 2.0):
        """
        Initialize the game.

        Args:
            world_width: Width of the game world
            world_height: Height of the game world
            gravity: Acceleration due to gravity
            pipe_speed: Speed at which pipes move leftward
        """
        self.world_width = world_width
        self.world_height = world_height
        self.gravity = gravity
        self.pipe_speed = pipe_speed
        
        # Create the bird at a default position
        self.bird = Bird(
            x=100,
            y=300,
            width=30,
            height=20,
            flap_impulse=8.0,
            gravity=gravity
        )
        
        # Initialize pipes list
        self.pipes: List[Pipe] = []
        
        # Game state
        self.score = 0
        self.state = 'running'  # 'running', 'game_over', 'completed'
        self.end_when_no_pipes = True

    def step(self) -> None:
        """
        Advance the game by one time step.
        
        Applies gravity to the bird, moves pipes, checks collisions,
        updates scores, and handles game state transitions.
        """
        if self.state != 'running':
            return
            
        # Apply gravity to the bird
        self.bird.apply_gravity(self.gravity)
        
        # Update bird position
        self.bird.update_position()
        
        # Check if bird hits boundaries
        if bird_hits_boundary(self.bird, self.world_height):
            self.state = 'game_over'
            self.bird.collided = True
            return
            
        # Move pipes
        for pipe in self.pipes:
            pipe.move(-self.pipe_speed)
            
        # Check collisions with pipes
        for pipe in self.pipes:
            if not pipe.active:
                continue
                
            if bird_hits_pipe(self.bird, pipe, self.world_height):
                self.state = 'game_over'
                self.bird.collided = True
                return
                
            # Check if bird has passed the pipe and hasn't been scored yet
            if not pipe.scored and self.bird.x > pipe.x + pipe.width:
                self.score += 1
                pipe.scored = True
                
        # Remove inactive pipes and check for completion
        self.pipes = [pipe for pipe in self.pipes if pipe.active]
        
        # Mark pipes as inactive if they've moved off-screen
        for pipe in self.pipes:
            if pipe.x + pipe.width < 0:
                pipe.active = False
                
        # Check if game should complete due to no active pipes
        if self.end_when_no_pipes and not any(pipe.active for pipe in self.pipes):
            self.state = 'completed'

    def flap(self) -> None:
        """
        Make the bird flap.
        
        Applies a flap impulse to the bird's vertical velocity.
        """
        if self.state == 'running':
            self.bird.flap()

    def add_pipe(self, x: float, width: int, gap_y: float, gap_size: int) -> Pipe:
        """
        Add a new pipe to the game.

        Args:
            x: X position of the pipe
            width: Width of the pipe
            gap_y: Y position of the center of the gap
            gap_size: Height of the gap

        Returns:
            The newly created Pipe object
        """
        pipe = Pipe(x=x, width=width, gap_y=gap_y, gap_size=gap_size)
        self.pipes.append(pipe)
        return pipe

    def reset(self) -> None:
        """
        Reset the game to its initial state.
        
        Clears pipes, resets bird position and velocity, and resets score.
        """
        self.bird.reset(100, 300)
        self.pipes.clear()
        self.score = 0
        self.state = 'running'

    def get_state(self) -> Dict:
        """
        Get the current game state as a dictionary.

        Returns:
            Dictionary containing game state information
        """
        return {
            'score': self.score,
            'state': self.state,
            'bird': {
                'x': self.bird.x,
                'y': self.bird.y,
                'vy': self.bird.vy,
                'alive': self.bird.alive,
                'collided': self.bird.collided
            },
            'pipes': [
                {
                    'x': pipe.x,
                    'width': pipe.width,
                    'gap_y': pipe.gap_y,
                    'gap_size': pipe.gap_size,
                    'active': pipe.active,
                    'scored': pipe.scored
                }
                for pipe in self.pipes
            ]
        }