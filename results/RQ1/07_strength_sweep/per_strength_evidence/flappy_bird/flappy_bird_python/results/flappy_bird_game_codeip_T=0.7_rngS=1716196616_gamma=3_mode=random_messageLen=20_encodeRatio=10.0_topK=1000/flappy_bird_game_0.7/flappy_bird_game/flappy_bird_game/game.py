"""Game orchestration for the Flappy Bird implementation."""

from typing import Dict, List, Tuple
from .bird import Bird
from .pipe import Pipe
from .collision import bird_hits_boundary, bird_hits_pipe


class Game:
    """Orchestrates the Flappy Bird game mechanics.
    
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
        end_when_no_pipes (bool): Whether game ends when no pipes remain.
    """
    
    def __init__(self, world_width: int, world_height: int, gravity: float, 
                 pipe_speed: float) -> None:
        """Initialize the game with specified parameters.
        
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
        self.end_when_no_pipes = True
    
    def step(self) -> None:
        """Advance the game by one time step.
        
        Applies physics, moves pipes, checks collisions, and updates game state.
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
        
        # Check boundary collisions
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
        
        # Check scoring for passed pipes
        for pipe in self.pipes:
            if (pipe.active and not pipe.scored and 
                self.bird.x > pipe.x + pipe.width):
                self.score += 1
                pipe.scored = True
        
        # Check if all pipes are inactive and game should end
        if self.end_when_no_pipes and not any(pipe.active for pipe in self.pipes):
            self.state = 'completed'
    
    def flap(self) -> None:
        """Make the bird flap its wings."""
        if self.state == 'running':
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
        """Reset the game to its initial state."""
        self.bird.reset(x=100.0, y=300.0)
        self.pipes.clear()
        self.score = 0
        self.state = 'running'
    
    def get_state(self) -> Dict:
        """Get a dictionary representation of the current game state.
        
        Returns:
            Dict: Dictionary containing the game state information.
        """
        # Serialize bird state
        bird_state = {
            'x': self.bird.x,
            'y': self.bird.y,
            'vy': self.bird.vy,
            'alive': self.bird.alive
        }
        
        # Serialize pipes state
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
            'bird': bird_state,
            'pipes': pipes_state,
            'score': self.score,
            'state': self.state
        }