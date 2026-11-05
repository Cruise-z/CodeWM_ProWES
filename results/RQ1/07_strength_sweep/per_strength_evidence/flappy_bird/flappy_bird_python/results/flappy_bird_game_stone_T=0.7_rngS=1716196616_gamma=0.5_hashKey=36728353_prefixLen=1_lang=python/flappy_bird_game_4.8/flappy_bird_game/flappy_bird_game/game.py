"""Game orchestration for the Flappy Bird implementation."""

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
        Initialize the Game with specified parameters.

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
        
        # Initialize bird at default position
        self.bird = Bird(
            x=100.0,
            y=300.0,
            width=30,
            height=20
        )
        
        # Initialize empty list of pipes
        self.pipes: List[Pipe] = []
        
        # Game state and scoring
        self.score = 0
        self.state = 'running'  # 'running', 'game_over', 'completed'
        self.end_when_no_pipes = False

    def step(self) -> None:
        """
        Execute one step of the game simulation.
        Applies physics, checks collisions, updates scores, and manages game state.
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
            self._set_game_over()
            return
            
        # Check pipe collisions
        for pipe in self.pipes:
            if not pipe.active:
                continue
                
            if bird_hits_pipe(self.bird, pipe, self.world_height):
                self._set_game_over()
                return
                
            # Scoring: check if bird passed the pipe
            if not pipe.scored and pipe.x + pipe.width < self.bird.x:
                self.score += 1
                pipe.scored = True
        
        # Check if all pipes are off-screen and end condition is set
        if self.end_when_no_pipes:
            if not any(pipe.active for pipe in self.pipes):
                self.state = 'completed'

    def flap(self) -> None:
        """
        Make the bird flap.
        This increases the bird's vertical velocity upward.
        """
        if self.state == 'running':
            self.bird.flap()

    def add_pipe(self, x: float, width: int, gap_y: float, gap_size: int) -> Pipe:
        """
        Add a new pipe to the game.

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
        """
        Reset the game to its initial state.
        """
        # Reset bird to initial position
        self.bird.reset(x=100.0, y=300.0)
        
        # Clear pipes
        self.pipes.clear()
        
        # Reset game state
        self.score = 0
        self.state = 'running'

    def get_state(self) -> Dict[str, object]:
        """
        Get the current game state as a dictionary.

        Returns:
            Dictionary containing game state information
        """
        return {
            'score': self.score,
            'state': self.state
        }

    def _set_game_over(self) -> None:
        """
        Internal method to set the game to game over state.
        """
        self.state = 'game_over'
        self.bird.collided = True