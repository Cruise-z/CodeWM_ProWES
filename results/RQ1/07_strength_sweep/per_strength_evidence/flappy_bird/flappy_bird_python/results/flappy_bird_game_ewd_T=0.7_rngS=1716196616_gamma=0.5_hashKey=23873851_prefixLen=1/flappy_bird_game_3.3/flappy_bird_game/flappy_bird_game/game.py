"""Game orchestration module for the Flappy Bird implementation."""

from typing import List, Dict, Any
from .bird import Bird
from .pipe import Pipe
from .collision import (
    bird_hits_boundary,
    bird_hits_pipe
)


class Game:
    """Orchestrates the Flappy Bird game state and mechanics."""

    def __init__(self, world_width: int, world_height: int, gravity: float, 
                 pipe_speed: float, end_when_no_pipes: bool = False):
        """
        Initialize the game with specified parameters.

        Args:
            world_width: Width of the game world
            world_height: Height of the game world
            gravity: Gravity constant applied to the bird
            pipe_speed: Speed at which pipes move horizontally
            end_when_no_pipes: Whether to end game when no pipes remain
        """
        self.world_width = world_width
        self.world_height = world_height
        self.gravity = gravity
        self.pipe_speed = pipe_speed
        self.end_when_no_pipes = end_when_no_pipes
        
        # Initialize bird at starting position
        self.bird = Bird(x=100, y=300, width=30, height=20)
        
        # Initialize empty list of pipes
        self.pipes: List[Pipe] = []
        
        # Game state tracking
        self.score = 0
        self.state = 'running'  # 'running', 'game_over', 'completed'

    def step(self) -> None:
        """
        Advance the game by one time step.
        Applies physics, moves entities, checks collisions, and updates state.
        """
        if self.state != 'running':
            return
            
        # Apply gravity to bird
        self.bird.apply_gravity(self.gravity)
        
        # Update bird position
        self.bird.update_position()
        
        # Move all pipes
        for pipe in self.pipes:
            pipe.move(self.pipe_speed)
        
        # Check boundary collision
        if bird_hits_boundary(self.bird, self.world_height):
            self.state = 'game_over'
            self.bird.collided = True
            return
        
        # Check collisions with pipes
        for pipe in self.pipes:
            if not pipe.active:
                continue
                
            if bird_hits_pipe(self.bird, pipe, self.world_height):
                self.state = 'game_over'
                self.bird.collided = True
                return
        
        # Handle scoring for passed pipes
        for pipe in self.pipes:
            if not pipe.active:
                continue
                
            # Check if bird has passed the pipe's right edge and hasn't been scored yet
            if (not pipe.scored and 
                self.bird.x > pipe.x + pipe.width):
                
                pipe.scored = True
                self.score += 1
        
        # Remove inactive pipes and check for completion
        self.pipes = [pipe for pipe in self.pipes if pipe.active]
        
        # If end_when_no_pipes is true and no pipes remain, mark as completed
        if self.end_when_no_pipes and len(self.pipes) == 0:
            self.state = 'completed'

    def flap(self) -> None:
        """
        Make the bird flap.
        This applies an upward impulse to the bird's vertical velocity.
        """
        if self.state == 'running':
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
            The newly created pipe object
        """
        pipe = Pipe(x=x, width=width, gap_y=gap_y, gap_size=gap_size)
        self.pipes.append(pipe)
        return pipe

    def reset(self) -> None:
        """
        Reset the game to its initial state.
        Clears all pipes, resets bird position, and resets score and state.
        """
        # Reset bird to initial state
        self.bird.reset(x=100, y=300)
        
        # Clear pipes
        self.pipes.clear()
        
        # Reset game state
        self.score = 0
        self.state = 'running'

    def get_state(self) -> Dict[str, Any]:
        """
        Get a dictionary representation of the current game state.

        Returns:
            Dictionary containing game state information
        """
        # Prepare bird state
        bird_state = {
            'x': self.bird.x,
            'y': self.bird.y,
            'vy': self.bird.vy
        }
        
        # Prepare pipes state
        pipes_state = []
        for pipe in self.pipes:
            pipes_state.append({
                'x': pipe.x,
                'width': pipe.width,
                'gap_y': pipe.gap_y,
                'gap_size': pipe.gap_size,
                'active': pipe.active,
                'scored': pipe.scored
            })
        
        # Return full state
        return {
            'score': self.score,
            'game_over': self.state == 'game_over',
            'completed': self.state == 'completed',
            'bird': bird_state,
            'pipes': pipes_state
        }