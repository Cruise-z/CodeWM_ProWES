"""Game orchestration for the Flappy Bird implementation."""

from typing import Dict, List
from .bird import Bird
from .pipe import Pipe
from .collision import bird_hits_boundary, bird_hits_pipe


class Game:
    """Orchestrates the Flappy Bird game state and logic."""
    
    def __init__(self, world_width: int, world_height: int, gravity: float, pipe_speed: float,
                 bird_x: float = 80.0, bird_y: float = 300.0, bird_width: int = 30, 
                 bird_height: int = 20, end_when_no_pipes: bool = True):
        """
        Initialize a new Game instance.
        
        Args:
            world_width: Width of the game world
            world_height: Height of the game world
            gravity: Acceleration due to gravity
            pipe_speed: Speed at which pipes move leftward
            bird_x: Initial horizontal position of the bird
            bird_y: Initial vertical position of the bird
            bird_width: Width of the bird
            bird_height: Height of the bird
            end_when_no_pipes: Whether game ends when no active pipes remain
        """
        self.world_width = world_width
        self.world_height = world_height
        self.gravity = gravity
        self.pipe_speed = pipe_speed
        self.bird = Bird(bird_x, bird_y, bird_width, bird_height)
        self.pipes: List[Pipe] = []
        self.score = 0
        self.state = 'running'  # 'running', 'game_over', 'completed'
        self.end_when_no_pipes = end_when_no_pipes
    
    def flap(self) -> None:
        """Make the bird flap if it's alive."""
        if self.state == 'running':
            self.bird.flap()
    
    def add_pipe(self, x: float, width: int, gap_y: float, gap_size: int) -> Pipe:
        """
        Add a new pipe to the game.
        
        Args:
            x: Horizontal position of the pipe
            width: Width of the pipe
            gap_y: Vertical center of the gap in the pipe
            gap_size: Height of the gap in the pipe
            
        Returns:
            The newly created Pipe object
        """
        pipe = Pipe(x, width, gap_y, gap_size)
        self.pipes.append(pipe)
        return pipe
    
    def step(self) -> None:
        """
        Advance the game by one time step.
        
        Applies gravity to the bird, moves pipes, checks for collisions,
        updates scores, and handles game state transitions.
        """
        # If game is over or completed, do nothing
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
        
        # Move pipes and check for collisions
        for pipe in self.pipes:
            # Move pipe
            pipe.move(-self.pipe_speed)
            
            # Skip collision checking for inactive pipes
            if not pipe.active:
                continue
            
            # Check for collision with this pipe
            if bird_hits_pipe(self.bird, pipe, self.world_height):
                self.state = 'game_over'
                self.bird.collided = True
                return
            
            # Check for scoring (bird passed the pipe)
            if not pipe.scored and self.bird.x > pipe.x + pipe.width:
                self.score += 1
                pipe.scored = True
        
        # Remove off-screen pipes and check for game completion
        self.pipes = [pipe for pipe in self.pipes if pipe.x + pipe.width > 0]
        
        # If end_when_no_pipes is True and no active pipes remain, game is completed
        if self.end_when_no_pipes and not any(pipe.active for pipe in self.pipes):
            self.state = 'completed'
    
    def reset(self) -> None:
        """Reset the game to its initial state."""
        # Reset bird
        self.bird.reset(80.0, 300.0)
        
        # Clear pipes
        self.pipes.clear()
        
        # Reset score and state
        self.score = 0
        self.state = 'running'
    
    def get_state(self) -> Dict:
        """
        Get the current game state as a dictionary.
        
        Returns:
            Dictionary containing game state information
        """
        return {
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
                } for pipe in self.pipes
            ],
            'score': self.score,
            'state': self.state
        }