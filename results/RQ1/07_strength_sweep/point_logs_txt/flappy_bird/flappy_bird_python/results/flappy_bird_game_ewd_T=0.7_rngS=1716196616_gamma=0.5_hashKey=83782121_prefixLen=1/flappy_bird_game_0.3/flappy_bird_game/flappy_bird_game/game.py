"""
Game orchestration module for the Flappy Bird implementation.
Handles step sequencing, gravity, movement, collisions, scoring, reset, and completion.
"""

from typing import Dict, List
from .bird import Bird
from .pipe import Pipe
from .collision import (
    bird_hits_boundary,
    bird_hits_pipe
)


class Game:
    """
    Main game class that orchestrates the Flappy Bird gameplay.
    
    Attributes:
        world_width (int): Width of the game world
        world_height (int): Height of the game world
        gravity (float): Gravity constant applied to the bird
        pipe_speed (float): Speed at which pipes move horizontally
        bird (Bird): The bird entity in the game
        pipes (List[Pipe]): List of active pipes in the game
        score (int): Current game score
        state (str): Current game state ('running', 'game_over', 'completed')
        end_when_no_pipes (bool): Whether game ends when no active pipes remain
    """
    
    def __init__(self, world_width: int, world_height: int, gravity: float, 
                 pipe_speed: float, end_when_no_pipes: bool = True):
        """
        Initialize a new Game instance.
        
        Args:
            world_width (int): Width of the game world
            world_height (int): Height of the game world
            gravity (float): Gravity constant applied to the bird
            pipe_speed (float): Speed at which pipes move horizontally
            end_when_no_pipes (bool): Whether game ends when no active pipes remain
        """
        self.world_width = world_width
        self.world_height = world_height
        self.gravity = gravity
        self.pipe_speed = pipe_speed
        self.bird = Bird(x=100, y=300, width=30, height=30)
        self.pipes: List[Pipe] = []
        self.score = 0
        self.state = 'running'
        self.end_when_no_pipes = end_when_no_pipes
    
    def step(self) -> None:
        """
        Execute one game step.
        Applies gravity, updates positions, checks collisions, and handles scoring.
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
        
        # Handle scoring and pipe cleanup
        self._handle_scoring_and_cleanup()
        
        # Check if game should end due to no active pipes
        if self.end_when_no_pipes and not any(pipe.active for pipe in self.pipes):
            self.state = 'completed'
    
    def flap(self) -> None:
        """
        Make the bird flap.
        Applies an upward impulse to the bird's vertical velocity.
        """
        if self.state == 'running':
            self.bird.flap()
    
    def add_pipe(self, x: float, width: int, gap_y: float, gap_size: int) -> Pipe:
        """
        Add a new pipe to the game.
        
        Args:
            x (float): Horizontal position of the pipe
            width (int): Width of the pipe
            gap_y (float): Vertical center of the gap in the pipe
            gap_size (int): Height of the gap in the pipe
            
        Returns:
            Pipe: The newly created pipe instance
        """
        pipe = Pipe(x=x, width=width, gap_y=gap_y, gap_size=gap_size)
        self.pipes.append(pipe)
        return pipe
    
    def reset(self) -> None:
        """
        Reset the game to its initial state.
        Clears pipes, resets score, and repositions the bird.
        """
        self.bird.reset(x=100, y=300)
        self.pipes.clear()
        self.score = 0
        self.state = 'running'
    
    def get_state(self) -> Dict:
        """
        Get the current game state as a dictionary.
        
        Returns:
            Dict: Dictionary containing game state information
        """
        return {
            'state': self.state,
            'score': self.score,
            'bird': {
                'x': self.bird.x,
                'y': self.bird.y,
                'vy': self.bird.vy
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
    
    def _handle_scoring_and_cleanup(self) -> None:
        """
        Internal method to handle scoring and pipe cleanup.
        Checks if bird has passed pipes and marks them as scored.
        Removes inactive pipes from the game.
        """
        # Mark scored pipes and remove inactive ones
        active_pipes = []
        for pipe in self.pipes:
            if not pipe.active:
                continue
                
            # Check if bird passed the pipe
            if not pipe.scored and pipe.x + pipe.width < self.bird.x:
                pipe.scored = True
                self.score += 1
            
            # Keep active pipes
            active_pipes.append(pipe)
        
        # Update pipes list with only active ones
        self.pipes = active_pipes