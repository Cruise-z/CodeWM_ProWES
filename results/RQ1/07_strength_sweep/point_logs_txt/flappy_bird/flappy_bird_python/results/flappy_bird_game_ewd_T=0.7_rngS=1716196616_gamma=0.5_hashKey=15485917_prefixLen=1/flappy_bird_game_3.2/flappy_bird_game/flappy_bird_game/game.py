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
    
    This class handles the game loop, physics, collisions, scoring,
    and state management in a deterministic way.
    """

    def __init__(self, world_width: int, world_height: int, 
                 gravity: float = 0.5, pipe_speed: float = 2.0) -> None:
        """Initialize a new Game instance.
        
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
        
        # Game state
        self.bird = Bird(x=100, y=300, width=30, height=20)
        self.pipes: List[Pipe] = []
        self.score = 0
        self.state = 'running'  # 'running', 'game_over', 'completed'
        self.end_when_no_pipes = False

    def step(self) -> None:
        """Advance the game by one time step.
        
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
                
            # Check if bird passed the pipe (scoring)
            if not pipe.scored and pipe.x + pipe.width < self.bird.x:
                self.score += 1
                pipe.scored = True
        
        # Remove off-screen pipes
        self.pipes = [pipe for pipe in self.pipes if pipe.x + pipe.width > 0]
        
        # Check if game is completed (no active pipes and configured to end)
        if self.end_when_no_pipes and not any(pipe.active for pipe in self.pipes):
            self.state = 'completed'

    def flap(self) -> None:
        """Make the bird flap, applying upward impulse."""
        if self.state == 'running':
            self.bird.flap()

    def add_pipe(self, x: float, width: int, gap_y: float, gap_size: int) -> Pipe:
        """Add a new pipe to the game.
        
        Args:
            x: Horizontal position of the pipe
            width: Width of the pipe
            gap_y: Vertical center of the gap
            gap_size: Height of the gap
            
        Returns:
            The newly created Pipe instance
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
        
        # Reset game state
        self.score = 0
        self.state = 'running'
        self.end_when_no_pipes = False

    def get_state(self) -> Dict[str, object]:
        """Get the current game state as a dictionary.
        
        Returns:
            Dictionary containing current game state information
        """
        return {
            'score': self.score,
            'state': self.state,
            'bird_x': self.bird.x,
            'bird_y': self.bird.y,
            'bird_velocity': self.bird.vy
        }