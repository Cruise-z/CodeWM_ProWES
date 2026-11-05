"""Game orchestration module for the Flappy Bird implementation."""

from typing import Dict, List
from .bird import Bird
from .pipe import Pipe
from .collision import (
    bird_hits_boundary,
    bird_hits_pipe
)


class Game:
    """Orchestrates the Flappy Bird game logic with deterministic step-by-step execution."""

    def __init__(self, world_width: int, world_height: int, gravity: float, pipe_speed: float):
        """
        Initialize the game with specified parameters.

        Args:
            world_width: Width of the game world
            world_height: Height of the game world
            gravity: Gravity constant applied to the bird
            pipe_speed: Horizontal speed of pipes
        """
        self.world_width = world_width
        self.world_height = world_height
        self.gravity = gravity
        self.pipe_speed = pipe_speed
        
        # Initialize bird at starting position
        self.bird = Bird(x=100, y=300, width=30, height=30)
        
        # Initialize empty list of pipes
        self.pipes: List[Pipe] = []
        
        # Game state tracking
        self.score = 0
        self.state = "running"  # 'running', 'game_over', 'completed'
        self.end_when_no_pipes = False

    def step(self) -> None:
        """
        Execute one game step, applying physics, movement, and checking for collisions.
        This method advances the game state deterministically.
        """
        # Skip processing if game is over or completed
        if self.state != "running":
            return
            
        # Apply gravity to bird
        self.bird.apply_gravity(self.gravity)
        
        # Update bird position
        self.bird.update_position()
        
        # Check for boundary collision
        if bird_hits_boundary(self.bird, self.world_height):
            self.bird.collided = True
            self.state = "game_over"
            return
        
        # Move all pipes
        for pipe in self.pipes:
            pipe.move(-self.pipe_speed)
        
        # Check collisions with pipes
        for pipe in self.pipes:
            if pipe.active and bird_hits_pipe(self.bird, pipe, self.world_height):
                self.bird.collided = True
                self.state = "game_over"
                return
        
        # Handle scoring when bird passes through pipes
        for pipe in self.pipes:
            if (pipe.active and 
                not pipe.scored and 
                pipe.x + pipe.width < self.bird.x):
                self.score += 1
                pipe.scored = True
        
        # Remove inactive pipes (off-screen)
        self.pipes = [pipe for pipe in self.pipes if pipe.x + pipe.width > 0]
        
        # Check for game completion (no active pipes and flag set)
        if self.end_when_no_pipes and not any(pipe.active for pipe in self.pipes):
            self.state = "completed"

    def flap(self) -> None:
        """
        Make the bird flap, applying an upward impulse to its velocity.
        """
        if self.state == "running":
            self.bird.flap()

    def add_pipe(self, x: float, width: int, gap_y: float, gap_size: int) -> Pipe:
        """
        Add a new pipe to the game at the specified position and configuration.

        Args:
            x: Horizontal position of the pipe
            width: Width of the pipe
            gap_y: Vertical center position of the gap
            gap_size: Height of the gap

        Returns:
            The newly created Pipe object
        """
        pipe = Pipe(x=x, width=width, gap_y=gap_y, gap_size=gap_size)
        self.pipes.append(pipe)
        return pipe

    def reset(self) -> None:
        """
        Reset the game to its initial state.
        All pipes are removed, score is set to zero, and bird is reset to start position.
        """
        # Reset bird to initial state
        self.bird.reset(x=100, y=300)
        
        # Clear all pipes
        self.pipes.clear()
        
        # Reset game state
        self.score = 0
        self.state = "running"
        self.end_when_no_pipes = False

    def get_state(self) -> Dict:
        """
        Get current game state information.

        Returns:
            Dictionary containing game state information:
            - bird_x, bird_y: Bird's position
            - bird_velocity: Bird's vertical velocity
            - pipes: List of pipe positions and states
            - score: Current score
            - game_over: Boolean indicating if game is over
            - completed: Boolean indicating if game was completed
        """
        # Prepare pipe data for return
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
            'bird_x': self.bird.x,
            'bird_y': self.bird.y,
            'bird_velocity': self.bird.vy,
            'pipes': pipe_data,
            'score': self.score,
            'game_over': self.state == "game_over",
            'completed': self.state == "completed"
        }