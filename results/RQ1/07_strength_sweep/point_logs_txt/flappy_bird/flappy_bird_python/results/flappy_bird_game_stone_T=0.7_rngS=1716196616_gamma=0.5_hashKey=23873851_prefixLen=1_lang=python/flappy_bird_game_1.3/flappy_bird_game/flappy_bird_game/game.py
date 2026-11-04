"""Game orchestration module for the Flappy Bird implementation."""

from typing import Dict, List, Tuple
from flappy_bird_game.bird import Bird
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.collision import (
    bird_hits_boundary,
    bird_hits_pipe
)


class Game:
    """Orchestrates the Flappy Bird game state and mechanics.
    
    This class manages the game world, bird, pipes, and game state transitions.
    It provides a deterministic step-based API for game simulation.
    
    Attributes:
        world_width (int): Width of the game world.
        world_height (int): Height of the game world.
        gravity (float): Gravity constant applied to the bird.
        pipe_speed (float): Speed at which pipes move horizontally.
        bird (Bird): The bird entity in the game.
        pipes (List[Pipe]): List of active pipes in the game.
        score (int): Current game score.
        state (str): Current game state ('running', 'game_over', 'completed').
        end_when_no_pipes (bool): Whether game ends when no pipes remain.
    """
    
    def __init__(self, world_width: int, world_height: int, gravity: float, 
                 pipe_speed: float, end_when_no_pipes: bool = True) -> None:
        """Initialize a new Game instance.
        
        Args:
            world_width (int): Width of the game world.
            world_height (int): Height of the game world.
            gravity (float): Gravity constant applied to the bird.
            pipe_speed (float): Speed at which pipes move horizontally.
            end_when_no_pipes (bool): Whether game ends when no pipes remain.
        """
        self.world_width = world_width
        self.world_height = world_height
        self.gravity = gravity
        self.pipe_speed = pipe_speed
        self.bird = Bird(x=100.0, y=300.0, width=30, height=30)
        self.pipes: List[Pipe] = []
        self.score = 0
        self.state = 'running'
        self.end_when_no_pipes = end_when_no_pipes
    
    def step(self) -> None:
        """Advance the game state by one time step.
        
        Applies physics, moves pipes, checks collisions, and updates score.
        """
        if self.state != 'running':
            return
        
        # Apply gravity to bird
        self.bird.apply_gravity(self.gravity)
        
        # Update bird position
        self.bird.update_position()
        
        # Move pipes
        for pipe in self.pipes:
            pipe.move(-self.pipe_speed)
        
        # Check boundary collisions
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
        
        # Handle scoring
        for pipe in self.pipes:
            if not pipe.active:
                continue
                
            # Check if bird passed the pipe (trailing edge)
            if not pipe.scored and self.bird.x > pipe.x + pipe.width:
                self.score += 1
                pipe.scored = True
        
        # Remove off-screen pipes and potentially end game
        self.pipes = [pipe for pipe in self.pipes if pipe.x + pipe.width > 0]
        
        # Check if game should complete due to no pipes remaining
        if self.end_when_no_pipes and not self.pipes:
            self.state = 'completed'
    
    def flap(self) -> None:
        """Make the bird flap, applying an upward impulse."""
        if self.state == 'running':
            self.bird.flap()
    
    def add_pipe(self, x: float, width: int, gap_y: float, gap_size: int) -> Pipe:
        """Add a new pipe to the game.
        
        Args:
            x (float): Horizontal position of the pipe.
            width (int): Width of the pipe.
            gap_y (float): Vertical position of the gap center.
            gap_size (int): Height of the gap.
            
        Returns:
            Pipe: The newly created pipe object.
        """
        pipe = Pipe(x=x, width=width, gap_y=gap_y, gap_size=gap_size)
        self.pipes.append(pipe)
        return pipe
    
    def reset(self) -> None:
        """Reset the game to its initial state."""
        self.bird.reset(x=100.0, y=300.0)
        self.pipes.clear()
        self.score = 0
        self.state = 'running'
    
    def get_state(self) -> Dict:
        """Get a dictionary representation of the current game state.
        
        Returns:
            Dict: Dictionary containing game state information.
        """
        # Prepare bird state
        bird_state = {
            'x': self.bird.x,
            'y': self.bird.y,
            'vy': self.bird.vy,
            'width': self.bird.width,
            'height': self.bird.height,
            'alive': self.bird.alive,
            'collided': self.bird.collided
        }
        
        # Prepare pipes state
        pipes_state = []
        for pipe in self.pipes:
            pipe_state = {
                'x': pipe.x,
                'width': pipe.width,
                'gap_y': pipe.gap_y,
                'gap_size': pipe.gap_size,
                'active': pipe.active,
                'scored': pipe.scored
            }
            pipes_state.append(pipe_state)
        
        # Return full game state
        return {
            'world_width': self.world_width,
            'world_height': self.world_height,
            'gravity': self.gravity,
            'pipe_speed': self.pipe_speed,
            'bird': bird_state,
            'pipes': pipes_state,
            'score': self.score,
            'state': self.state,
            'end_when_no_pipes': self.end_when_no_pipes
        }