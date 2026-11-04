"""Game orchestration for the Flappy Bird implementation."""

from typing import List, Dict
from .bird import Bird
from .pipe import Pipe
from .collision import bird_hits_boundary, bird_hits_pipe


class Game:
    """Orchestrates the Flappy Bird game state and mechanics."""

    def __init__(self, world_width: int, world_height: int, gravity: float, 
                 pipe_speed: float, end_when_no_pipes: bool = True) -> None:
        """Initialize a new Game instance.
        
        Args:
            world_width: Width of the game world
            world_height: Height of the game world
            gravity: Acceleration due to gravity
            pipe_speed: Speed at which pipes move leftward
            end_when_no_pipes: Whether game ends when no active pipes remain
        """
        self.world_width = world_width
        self.world_height = world_height
        self.gravity = gravity
        self.pipe_speed = pipe_speed
        self.end_when_no_pipes = end_when_no_pipes
        
        # Initialize bird at starting position
        self.bird = Bird(x=100, y=300, gravity=gravity)
        
        # Initialize empty list of pipes
        self.pipes: List[Pipe] = []
        
        # Game state and score
        self.score = 0
        self.state = "running"  # 'running', 'game_over', 'completed'

    def step(self) -> None:
        """Advance the game by one time step.
        
        Applies gravity to the bird, updates bird position, moves pipes,
        checks for collisions, and handles scoring and game state changes.
        """
        if self.state != "running":
            return
            
        # Apply gravity to bird
        self.bird.apply_gravity(self.gravity)
        
        # Update bird position
        self.bird.update_position()
        
        # Check boundary collision
        if bird_hits_boundary(self.bird, self.world_height):
            self.state = "game_over"
            self.bird.collided = True
            return
            
        # Move pipes and check for collisions
        for pipe in self.pipes:
            # Move pipe leftward
            pipe.move(-self.pipe_speed)
            
            # Check if pipe is out of bounds (off-screen to the left)
            if pipe.x + pipe.width < 0:
                pipe.active = False
                continue
                
            # Check pipe collision (only if active and not yet scored)
            if pipe.active and not pipe.scored:
                if bird_hits_pipe(self.bird, pipe, self.world_height):
                    self.state = "game_over"
                    self.bird.collided = True
                    return
                    
                # Check scoring - bird crosses right edge of pipe
                # Only score if bird hasn't been scored for this pipe yet
                if not pipe.scored and self.bird.x > pipe.x + pipe.width:
                    pipe.scored = True
                    self.score += 1
        
        # Remove inactive pipes
        self.pipes = [pipe for pipe in self.pipes if pipe.active]
        
        # Check if game should end due to no active pipes
        if self.end_when_no_pipes and not any(p.active for p in self.pipes):
            self.state = "completed"

    def flap(self) -> None:
        """Make the bird flap, applying an upward impulse."""
        if self.state == "running":
            self.bird.flap()

    def add_pipe(self, x: float, width: int, gap_y: float, gap_size: int) -> Pipe:
        """Add a new pipe to the game.
        
        Args:
            x: X-coordinate of the pipe's left edge
            width: Width of the pipe
            gap_y: Y-coordinate of the top of the pipe gap
            gap_size: Height of the pipe gap
            
        Returns:
            The newly created Pipe instance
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
        
        # Reset game state and score
        self.score = 0
        self.state = "running"

    def get_state(self) -> Dict:
        """Get a dictionary representation of the current game state.
        
        Returns:
            Dictionary containing game state information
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
                }
                for pipe in self.pipes
            ],
            "score": self.score,
            "state": self.state
        }