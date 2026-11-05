"""Game orchestration for the Flappy Bird implementation."""

from typing import Dict, List
from .bird import Bird
from .pipe import Pipe
from .collision import bird_hits_boundary, bird_hits_pipe


class Game:
    """Orchestrates the Flappy Bird game state and logic."""

    def __init__(self, world_width: int, world_height: int, gravity: float, pipe_speed: float):
        """
        Initialize a new Game instance.

        Args:
            world_width: Width of the game world
            world_height: Height of the game world
            gravity: Acceleration due to gravity
            pipe_speed: Speed at which pipes move horizontally
        """
        self.world_width = world_width
        self.world_height = world_height
        self.gravity = gravity
        self.pipe_speed = pipe_speed
        self.bird = Bird(
            x=100,
            y=world_height // 2,
            width=30,
            height=20
        )
        self.pipes: List[Pipe] = []
        self.score = 0
        self.state = 'running'  # 'running', 'game_over', 'completed'
        self.end_when_no_pipes = True

    def step(self) -> None:
        """
        Advance the game by one step.
        
        Applies gravity to the bird, moves pipes, checks collisions,
        handles scoring, and updates game state.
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
            if pipe.active and bird_hits_pipe(self.bird, pipe, self.world_height):
                self.state = 'game_over'
                self.bird.collided = True
                return

        # Handle scoring
        for pipe in self.pipes:
            if pipe.active and not pipe.scored and pipe.x + pipe.width < self.bird.x:
                self.score += 1
                pipe.scored = True

        # Check if game should complete (no active pipes and end_when_no_pipes is True)
        if self.end_when_no_pipes and not any(pipe.active for pipe in self.pipes):
            self.state = 'completed'

    def flap(self) -> None:
        """
        Make the bird flap.
        
        Applies an upward impulse to the bird's vertical velocity.
        """
        if self.state == 'running':
            self.bird.flap()

    def add_pipe(self, x: float, width: int, gap_y: float, gap_size: int) -> Pipe:
        """
        Add a new pipe to the game.

        Args:
            x: X-coordinate of the pipe's left edge
            width: Width of the pipe
            gap_y: Y-coordinate of the top edge of the gap
            gap_size: Height of the gap between pipes

        Returns:
            The newly created Pipe instance
        """
        new_pipe = Pipe(x, width, gap_y, gap_size)
        self.pipes.append(new_pipe)
        return new_pipe

    def reset(self) -> None:
        """
        Reset the game to its initial state.
        
        Resets bird position, clears pipes, resets score and state.
        """
        self.bird.reset(100, self.world_height // 2)
        self.pipes.clear()
        self.score = 0
        self.state = 'running'

    def get_state(self) -> Dict:
        """
        Get a dictionary representation of the current game state.
        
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