"""Game orchestration module for the Flappy Bird implementation."""

from typing import Dict, List
from .bird import Bird
from .pipe import Pipe
from .collision import (
    bird_hits_boundary,
    bird_hits_pipe
)


class Game:
    """Orchestrates the Flappy Bird game logic.
    
    This class manages the game state, bird physics, pipe movement,
    collision detection, scoring, and game flow control.
    
    Attributes:
        world_width (int): Width of the game world.
        world_height (int): Height of the game world.
        gravity (float): Gravity constant applied to the bird.
        pipe_speed (float): Speed at which pipes move horizontally.
        bird (Bird): The bird entity in the game.
        pipes (List[Pipe]): List of active pipes in the game.
        score (int): Current game score.
        state (str): Current game state ('running', 'game_over', 'completed').
        end_when_no_pipes (bool): Whether to end game when no pipes remain.
    """
    
    def __init__(self, world_width: int, world_height: int, gravity: float, 
                 pipe_speed: float) -> None:
        """Initialize a new Game instance.
        
        Args:
            world_width (int): Width of the game world.
            world_height (int): Height of the game world.
            gravity (float): Gravity constant applied to the bird.
            pipe_speed (float): Speed at which pipes move horizontally.
        """
        self.world_width = world_width
        self.world_height = world_height
        self.gravity = gravity
        self.pipe_speed = pipe_speed
        self.bird = Bird(x=100.0, y=300.0, width=30, height=20)
        self.pipes: List[Pipe] = []
        self.score = 0
        self.state = 'running'
        self.end_when_no_pipes = False
    
    def step(self) -> None:
        """Advance the game state by one time step.
        
        This method applies gravity to the bird, updates bird position,
        moves pipes, checks for collisions, handles scoring, and manages
        game state transitions.
        """
        # Reset collision flag
        self.bird.collided = False
        
        # Apply gravity to bird
        self.bird.apply_gravity(self.gravity)
        
        # Update bird position
        self.bird.update_position()
        
        # Move pipes
        for pipe in self.pipes:
            pipe.move(-self.pipe_speed)
        
        # Check boundary collision
        if bird_hits_boundary(self.bird, self.world_height):
            self.state = 'game_over'
            self.bird.collided = True
            return
        
        # Check pipe collisions
        for pipe in self.pipes:
            if pipe.active and bird_hits_pipe(self.bird, pipe, self.world_height):
                self.state = 'game_over'
                self.bird.collided = True
                return
        
        # Handle scoring for passed pipes
        for pipe in self.pipes:
            if (pipe.active and 
                not pipe.scored and 
                pipe.x + pipe.width < self.bird.x):
                self.score += 1
                pipe.scored = True
        
        # Deactivate pipes that have moved off-screen
        for pipe in self.pipes:
            if pipe.x + pipe.width < 0:
                pipe.active = False
        
        # Check for game completion when no pipes remain
        if (self.end_when_no_pipes and 
            not any(pipe.active for pipe in self.pipes)):
            self.state = 'completed'
    
    def flap(self) -> None:
        """Make the bird flap, applying an upward impulse."""
        self.bird.flap()
    
    def add_pipe(self, x: float, width: int, gap_y: float, gap_size: int) -> Pipe:
        """Add a new pipe to the game.
        
        Args:
            x (float): Horizontal position of the pipe.
            width (int): Width of the pipe.
            gap_y (float): Vertical position of the pipe's gap center.
            gap_size (int): Height of the pipe's gap.
            
        Returns:
            Pipe: The newly created pipe object.
        """
        pipe = Pipe(x=x, width=width, gap_y=gap_y, gap_size=gap_size)
        self.pipes.append(pipe)
        return pipe
    
    def reset(self) -> None:
        """Reset the game to its initial state.
        
        This restores the bird to its starting position, clears pipes,
        resets score, and sets game state back to 'running'.
        """
        self.bird.reset(x=100.0, y=300.0)
        self.pipes.clear()
        self.score = 0
        self.state = 'running'
    
    def get_state(self) -> Dict:
        """Get a dictionary representation of the current game state.
        
        Returns:
            Dict: Dictionary containing current game state information.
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
            'world_width': self.world_width,
            'world_height': self.world_height,
            'gravity': self.gravity,
            'pipe_speed': self.pipe_speed,
            'bird_x': self.bird.x,
            'bird_y': self.bird.y,
            'bird_vy': self.bird.vy,
            'bird_alive': self.bird.alive,
            'bird_collided': self.bird.collided,
            'pipes': pipe_data,
            'score': self.score,
            'state': self.state
        }