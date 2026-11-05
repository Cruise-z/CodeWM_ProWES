"""Game orchestration for the Flappy Bird implementation."""

from typing import List, Dict
from .bird import Bird
from .pipe import Pipe
from .collision import bird_hits_boundary, bird_hits_pipe


class Game:
    """Orchestrates the Flappy Bird game state and mechanics.
    
    This class manages the game loop, bird physics, pipe movement,
    collision detection, scoring, and game state transitions.
    
    Attributes:
        world_width (int): Width of the game world.
        world_height (int): Height of the game world.
        gravity (float): Acceleration due to gravity.
        pipe_speed (float): Speed at which pipes move leftward.
        bird (Bird): The bird character in the game.
        pipes (List[Pipe]): List of active pipes in the game.
        score (int): Current score of the game.
        state (str): Current state of the game ('running', 'game_over', 'completed').
        end_when_no_pipes (bool): Whether the game ends when no active pipes remain.
    """
    
    def __init__(self, 
                 world_width: int = 400, 
                 world_height: int = 600, 
                 gravity: float = 0.5, 
                 pipe_speed: float = 2.0):
        """Initialize a new Game instance.
        
        Args:
            world_width (int): Width of the game world.
            world_height (int): Height of the game world.
            gravity (float): Acceleration due to gravity.
            pipe_speed (float): Speed at which pipes move leftward.
        """
        self.world_width = world_width
        self.world_height = world_height
        self.gravity = gravity
        self.pipe_speed = pipe_speed
        self.bird = Bird()
        self.pipes: List[Pipe] = []
        self.score = 0
        self.state = "running"
        self.end_when_no_pipes = True
    
    def step(self) -> None:
        """Advance the game by one time step.
        
        Applies gravity to the bird, updates bird position,
        moves pipes, checks collisions, and handles scoring.
        """
        if self.state != "running":
            return
        
        # Apply gravity to the bird
        self.bird.apply_gravity(self.gravity)
        
        # Update bird position
        self.bird.update_position()
        
        # Check if bird hits boundaries
        if bird_hits_boundary(self.bird, self.world_height):
            self.state = "game_over"
            self.bird.collided = True
            self.bird.alive = False
            return
        
        # Move pipes and check for collisions
        for pipe in self.pipes:
            # Move the pipe
            pipe.move(-self.pipe_speed)
            
            # Check if bird hits this pipe
            if bird_hits_pipe(self.bird, pipe, self.world_height):
                self.state = "game_over"
                self.bird.collided = True
                self.bird.alive = False
                return
            
            # Handle scoring when bird passes a pipe
            if not pipe.scored and pipe.active and self.bird.x > pipe.x + pipe.width:
                pipe.scored = True
                self.score += 1
        
        # Remove pipes that have moved off-screen and are no longer active
        self.pipes = [pipe for pipe in self.pipes if pipe.x + pipe.width > 0]
        
        # Check if game should end due to no active pipes
        if self.end_when_no_pipes and not any(pipe.active for pipe in self.pipes):
            self.state = "completed"
    
    def flap(self) -> None:
        """Make the bird flap, applying an upward impulse if the game is running."""
        if self.state == "running":
            self.bird.flap()
    
    def add_pipe(self, x: float, width: int, gap_y: float, gap_size: int) -> Pipe:
        """Add a new pipe to the game.
        
        Args:
            x (float): X-coordinate of the pipe.
            width (int): Width of the pipe.
            gap_y (float): Y-coordinate of the center of the pipe gap.
            gap_size (int): Height of the pipe gap.
            
        Returns:
            Pipe: The newly created pipe object.
        """
        pipe = Pipe(x, width, gap_y, gap_size)
        self.pipes.append(pipe)
        return pipe
    
    def reset(self) -> None:
        """Reset the game to its initial state."""
        self.bird.reset(100.0, 300.0)
        self.pipes.clear()
        self.score = 0
        self.state = "running"
    
    def get_state(self) -> Dict:
        """Get a dictionary representation of the current game state.
        
        Returns:
            Dict: Dictionary containing game state information.
        """
        return {
            "world_width": self.world_width,
            "world_height": self.world_height,
            "gravity": self.gravity,
            "pipe_speed": self.pipe_speed,
            "bird": {
                "x": self.bird.x,
                "y": self.bird.y,
                "vy": self.bird.vy,
                "alive": self.bird.alive,
                "collided": self.bird.collided
            },
            "pipes": [
                {
                    "x": pipe.x,
                    "width": pipe.width,
                    "gap_y": pipe.gap_y,
                    "gap_size": pipe.gap_size,
                    "active": pipe.active,
                    "scored": pipe.scored
                } for pipe in self.pipes
            ],
            "score": self.score,
            "state": self.state,
            "end_when_no_pipes": self.end_when_no_pipes
        }