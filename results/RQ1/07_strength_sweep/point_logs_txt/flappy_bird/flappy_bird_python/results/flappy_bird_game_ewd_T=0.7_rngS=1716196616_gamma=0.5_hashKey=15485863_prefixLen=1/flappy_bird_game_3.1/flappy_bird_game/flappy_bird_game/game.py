"""Game orchestration module for the Flappy Bird implementation."""

from typing import List, Dict, Any
from flappy_bird_game.bird import Bird
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.collision import bird_hits_boundary, bird_hits_pipe


class Game:
    """Orchestrates the Flappy Bird game mechanics with deterministic step-based updates."""

    def __init__(self, world_width: int, world_height: int, gravity: float, pipe_speed: float, 
                 end_when_no_pipes: bool = False):
        """Initialize the game with world dimensions, physics parameters, and settings.
        
        Args:
            world_width: Width of the game world
            world_height: Height of the game world
            gravity: Gravitational acceleration applied to the bird
            pipe_speed: Horizontal speed at which pipes move toward the bird
            end_when_no_pipes: Whether to end the game when no pipes remain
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
        self.state = "running"  # 'running', 'game_over', 'completed'

    def flap(self) -> None:
        """Make the bird flap, applying an upward impulse to its velocity."""
        if self.state == "running":
            self.bird.flap()

    def step(self) -> None:
        """Advance the game by one time step.
        
        Applies gravity, updates bird position, moves pipes, checks collisions,
        handles scoring, and manages game state transitions.
        """
        # Early exit if game is not running
        if self.state != "running":
            return
            
        # Apply gravity to bird
        self.bird.apply_gravity(self.gravity)
        
        # Update bird position
        self.bird.update_position()
        
        # Move all pipes
        for pipe in self.pipes:
            pipe.move(-self.pipe_speed)
            
        # Check for boundary collision
        if bird_hits_boundary(self.bird, self.world_height):
            self.state = "game_over"
            self.bird.collided = True
            return
            
        # Check for pipe collisions
        for pipe in self.pipes:
            if pipe.active and bird_hits_pipe(self.bird, pipe, self.world_height):
                self.state = "game_over"
                self.bird.collided = True
                return
                
        # Handle scoring
        for pipe in self.pipes:
            if (pipe.active and 
                not pipe.scored and 
                pipe.x + pipe.width < self.bird.x):
                self.score += 1
                pipe.scored = True
                
        # Remove inactive pipes and check for game completion
        self.pipes = [pipe for pipe in self.pipes if pipe.x + pipe.width > 0]
        if self.end_when_no_pipes and not any(pipe.active for pipe in self.pipes):
            self.state = "completed"

    def add_pipe(self, x: float, width: int, gap_y: float, gap_size: int) -> Pipe:
        """Add a new pipe to the game at the specified position and configuration.
        
        Args:
            x: X-coordinate of the pipe's left edge
            width: Width of the pipe
            gap_y: Y-coordinate of the center of the gap
            gap_size: Height of the gap between pipe sections
            
        Returns:
            The newly created Pipe object
        """
        pipe = Pipe(x=x, width=width, gap_y=gap_y, gap_size=gap_size)
        self.pipes.append(pipe)
        return pipe

    def reset(self) -> None:
        """Reset the game to its initial state.
        
        Restores bird to starting position, clears pipes, resets score and state.
        """
        # Reset bird to initial state
        self.bird.reset(x=100, y=300)
        
        # Clear all pipes
        self.pipes.clear()
        
        # Reset game state
        self.score = 0
        self.state = "running"

    def get_state(self) -> Dict[str, Any]:
        """Get a dictionary representation of the current game state.
        
        Returns:
            Dictionary containing:
            - bird: Dictionary with bird's properties (x, y, vy, alive, collided)
            - pipes: List of dictionaries with pipe properties
            - score: Current game score
            - state: Current game state ('running', 'game_over', 'completed')
        """
        # Prepare bird data
        bird_data = {
            "x": self.bird.x,
            "y": self.bird.y,
            "vy": self.bird.vy,
            "alive": self.bird.alive,
            "collided": self.bird.collided
        }
        
        # Prepare pipes data
        pipes_data = []
        for pipe in self.pipes:
            pipe_data = {
                "x": pipe.x,
                "width": pipe.width,
                "gap_y": pipe.gap_y,
                "gap_size": pipe.gap_size,
                "active": pipe.active,
                "scored": pipe.scored
            }
            pipes_data.append(pipe_data)
            
        # Return full game state
        return {
            "bird": bird_data,
            "pipes": pipes_data,
            "score": self.score,
            "state": self.state
        }