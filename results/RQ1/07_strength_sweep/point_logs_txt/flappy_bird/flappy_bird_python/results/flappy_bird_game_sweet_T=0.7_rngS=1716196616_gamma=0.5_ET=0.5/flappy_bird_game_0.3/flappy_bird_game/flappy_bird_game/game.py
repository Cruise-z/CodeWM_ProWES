"""Game orchestration for the Flappy Bird implementation."""

from typing import Dict, List
from flappy_bird_game.bird import Bird
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.collision import (
    bird_hits_boundary,
    bird_hits_pipe
)


class Game:
    """Orchestrates the Flappy Bird game mechanics.
    
    This class handles the game loop, physics, collision detection,
    scoring, and state management in a deterministic manner.
    
    Attributes:
        world_width (int): The width of the game world.
        world_height (int): The height of the game world.
        gravity (float): The gravitational force applied to the bird.
        pipe_speed (float): The speed at which pipes move horizontally.
        bird (Bird): The bird entity in the game.
        pipes (List[Pipe]): List of active pipes in the game.
        score (int): Current game score.
        state (str): Current game state ('running', 'game_over', 'completed').
        end_when_no_pipes (bool): Whether the game ends when no pipes remain.
    """

    def __init__(self, world_width: int, world_height: int, 
                 gravity: float, pipe_speed: float):
        """Initialize a new Game instance.
        
        Args:
            world_width (int): The width of the game world.
            world_height (int): The height of the game world.
            gravity (float): The gravitational force applied to the bird.
            pipe_speed (float): The speed at which pipes move horizontally.
        """
        self.world_width = world_width
        self.world_height = world_height
        self.gravity = gravity
        self.pipe_speed = pipe_speed
        
        # Initialize the bird at a default position
        self.bird = Bird(x=100, y=300, width=30, height=20)
        
        # Initialize empty list of pipes
        self.pipes: List[Pipe] = []
        
        # Initialize game state and score
        self.score = 0
        self.state = 'running'
        self.end_when_no_pipes = False

    def step(self) -> None:
        """Advance the game state by one time step.
        
        Applies gravity to the bird, moves pipes, checks for collisions,
        updates scores, and manages game state transitions.
        """
        # Early exit if game is over
        if self.state != 'running':
            return
            
        # Apply gravity to the bird
        self.bird.apply_gravity(self.gravity)
        
        # Update bird position
        self.bird.update_position()
        
        # Check for boundary collision
        if bird_hits_boundary(self.bird, self.world_height):
            self.state = 'game_over'
            self.bird.collided = True
            return
        
        # Move all pipes
        for pipe in self.pipes:
            pipe.move(-self.pipe_speed)
        
        # Check for collisions with pipes
        for pipe in self.pipes:
            if pipe.active and bird_hits_pipe(self.bird, pipe, self.world_height):
                self.state = 'game_over'
                self.bird.collided = True
                return
        
        # Handle scoring when bird passes pipes
        for pipe in self.pipes:
            if (pipe.active and not pipe.scored and 
                pipe.x + pipe.width < self.bird.x):
                self.score += 1
                pipe.scored = True
        
        # Remove inactive pipes (those that have moved off-screen)
        self.pipes = [pipe for pipe in self.pipes if pipe.x + pipe.width > 0]
        
        # Check for game completion condition
        if self.end_when_no_pipes and not self.pipes:
            self.state = 'completed'

    def flap(self) -> None:
        """Make the bird flap, applying an upward impulse."""
        if self.state == 'running':
            self.bird.flap()

    def add_pipe(self, x: float, width: int, gap_y: float, gap_size: int) -> Pipe:
        """Add a new pipe to the game.
        
        Args:
            x (float): The x-coordinate of the pipe.
            width (int): The width of the pipe.
            gap_y (float): The y-coordinate of the center of the gap.
            gap_size (int): The height of the gap between pipes.
            
        Returns:
            Pipe: The newly created pipe object.
        """
        pipe = Pipe(x=x, width=width, gap_y=gap_y, gap_size=gap_size)
        self.pipes.append(pipe)
        return pipe

    def reset(self) -> None:
        """Reset the game to its initial state."""
        # Reset bird to initial position
        self.bird.reset(x=100, y=300)
        
        # Clear pipes
        self.pipes.clear()
        
        # Reset score and state
        self.score = 0
        self.state = 'running'

    def get_state(self) -> Dict[str, object]:
        """Get the current game state as a dictionary.
        
        Returns:
            Dict[str, object]: A dictionary containing game state information.
        """
        return {
            'world_width': self.world_width,
            'world_height': self.world_height,
            'gravity': self.gravity,
            'pipe_speed': self.pipe_speed,
            'bird': {
                'x': self.bird.x,
                'y': self.bird.y,
                'vy': self.bird.vy,
                'width': self.bird.width,
                'height': self.bird.height,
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
                } for pipe in self.pipes
            ],
            'score': self.score,
            'state': self.state,
            'end_when_no_pipes': self.end_when_no_pipes
        }