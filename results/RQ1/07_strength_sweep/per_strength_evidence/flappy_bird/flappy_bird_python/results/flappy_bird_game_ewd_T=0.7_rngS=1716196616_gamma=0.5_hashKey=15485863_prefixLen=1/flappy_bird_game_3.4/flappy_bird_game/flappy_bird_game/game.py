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
            gravity: Gravity constant affecting bird's descent
            pipe_speed: Horizontal speed of pipes moving toward the bird
            end_when_no_pipes: Whether game should complete when no pipes remain
        """
        self.world_width = world_width
        self.world_height = world_height
        self.gravity = gravity
        self.pipe_speed = pipe_speed
        self.end_when_no_pipes = end_when_no_pipes
        
        # Initialize bird at starting position
        self.bird = Bird(x=100, y=300, width=30, height=20)
        
        # Initialize empty pipe list
        self.pipes: List[Pipe] = []
        
        # Game state tracking
        self.score = 0
        self.state = "running"  # 'running', 'game_over', 'completed'

    def flap(self) -> None:
        """Make the bird flap, applying upward impulse to its velocity."""
        if self.state == "running":
            self.bird.flap()

    def step(self) -> None:
        """Advance the game by one time step.
        
        Applies physics, updates positions, checks collisions, and manages scoring.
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
            
        # Check boundary collision
        if bird_hits_boundary(self.bird, self.world_height):
            self.state = "game_over"
            self.bird.collided = True
            return
            
        # Check pipe collisions
        for pipe in self.pipes:
            if not pipe.active:
                continue
                
            if bird_hits_pipe(self.bird, pipe, self.world_height):
                self.state = "game_over"
                self.bird.collided = True
                return
                
            # Scoring: check if bird passed the pipe
            if not pipe.scored and pipe.x + pipe.width < self.bird.x:
                pipe.scored = True
                self.score += 1
                
        # Check for game completion when no pipes remain and end_when_no_pipes is True
        if self.end_when_no_pipes and not any(pipe.active for pipe in self.pipes):
            self.state = "completed"

    def add_pipe(self, x: float, width: int, gap_y: float, gap_size: int) -> Pipe:
        """Add a new pipe to the game at the specified position and configuration.
        
        Args:
            x: Horizontal position of the pipe
            width: Width of the pipe
            gap_y: Vertical center of the gap in the pipe
            gap_size: Height of the gap in the pipe
            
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
        # Reset bird
        self.bird.reset(x=100, y=300)
        
        # Clear pipes
        self.pipes.clear()
        
        # Reset game state
        self.score = 0
        self.state = "running"

    def get_state(self) -> Dict[str, Any]:
        """Get a dictionary representation of the current game state.
        
        Returns:
            Dictionary containing bird state, pipe states, score, and game state
        """
        # Prepare bird state
        bird_state = {
            "x": self.bird.x,
            "y": self.bird.y,
            "vy": self.bird.vy,
            "alive": self.bird.alive,
            "collided": self.bird.collided
        }
        
        # Prepare pipe states
        pipes_state = []
        for pipe in self.pipes:
            pipe_state = {
                "x": pipe.x,
                "width": pipe.width,
                "gap_y": pipe.gap_y,
                "gap_size": pipe.gap_size,
                "active": pipe.active,
                "scored": pipe.scored
            }
            pipes_state.append(pipe_state)
            
        # Return full game state
        return {
            "bird": bird_state,
            "pipes": pipes_state,
            "score": self.score,
            "state": self.state
        }