"""Game orchestration module for the Flappy Bird implementation."""

from typing import List, Dict, Tuple
from flappy_bird_game.bird import Bird
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.collision import bird_hits_boundary, bird_hits_pipe


class Game:
    """Orchestrates the Flappy Bird game mechanics with deterministic step-based updates."""

    def __init__(self, world_width: int, world_height: int, gravity: float, pipe_speed: float):
        """
        Initialize the game with world dimensions, physics parameters, and default entities.

        Args:
            world_width: Width of the game world
            world_height: Height of the game world
            gravity: Gravity constant applied to the bird
            pipe_speed: Speed at which pipes move horizontally
        """
        self.world_width = world_width
        self.world_height = world_height
        self.gravity = gravity
        self.pipe_speed = pipe_speed
        
        # Create initial bird at starting position
        self.bird = Bird(x=100, y=300, width=30, height=20)
        
        # Initialize empty pipe list
        self.pipes: List[Pipe] = []
        
        # Game state tracking
        self.score = 0
        self.state = 'running'  # 'running', 'game_over', 'completed'
        self.end_when_no_pipes = False

    def flap(self) -> None:
        """
        Make the bird flap if it's alive.
        This action changes the bird's vertical velocity.
        """
        if self.bird.alive:
            self.bird.flap()

    def step(self) -> None:
        """
        Execute one simulation step of the game.
        Applies physics, updates positions, checks collisions, and manages scoring.
        """
        # Early exit if game is over
        if self.state != 'running':
            return
            
        # Apply gravity to bird
        self.bird.apply_gravity(self.gravity)
        
        # Update bird position
        self.bird.update_position()
        
        # Move all pipes
        for pipe in self.pipes:
            pipe.move(self.pipe_speed)
            
        # Check boundary collisions
        if bird_hits_boundary(self.bird, self.world_height):
            self.bird.collided = True
            self.state = 'game_over'
            return
            
        # Check pipe collisions
        for pipe in self.pipes:
            if not pipe.active:
                continue
                
            if bird_hits_pipe(self.bird, pipe, self.world_height):
                self.bird.collided = True
                self.state = 'game_over'
                return
                
        # Handle scoring when bird passes through pipes
        for pipe in self.pipes:
            if not pipe.active or pipe.scored:
                continue
                
            # Bird passed the right edge of the pipe
            if self.bird.x > pipe.x + pipe.width:
                self.score += 1
                pipe.scored = True
                
        # Remove off-screen pipes and check completion
        self._cleanup_pipes()
        
        # Check if game should complete due to no active pipes
        if self.end_when_no_pipes and not any(pipe.active for pipe in self.pipes):
            self.state = 'completed'

    def _cleanup_pipes(self) -> None:
        """
        Remove pipes that are no longer needed (off-screen).
        This also handles marking pipes as inactive when they pass the bird.
        """
        # Mark pipes as inactive when they pass the bird
        for pipe in self.pipes:
            if pipe.active and pipe.x + pipe.width < 0:
                pipe.active = False
                
        # Filter out inactive pipes from the list
        self.pipes = [pipe for pipe in self.pipes if pipe.active]

    def add_pipe(self, x: float, width: int, gap_y: float, gap_size: int) -> Pipe:
        """
        Add a new pipe to the game.

        Args:
            x: X-coordinate of the pipe's left edge
            width: Width of the pipe
            gap_y: Y-coordinate of the center of the gap
            gap_size: Height of the gap between pipes

        Returns:
            The newly created Pipe object
        """
        pipe = Pipe(x=x, width=width, gap_y=gap_y, gap_size=gap_size)
        self.pipes.append(pipe)
        return pipe

    def reset(self) -> None:
        """
        Reset the game to its initial state.
        Bird, pipes, score, and state are all restored to defaults.
        """
        # Reset bird to initial state
        self.bird.reset(x=100, y=300)
        
        # Clear pipes
        self.pipes.clear()
        
        # Reset game state
        self.score = 0
        self.state = 'running'

    def get_state(self) -> Dict:
        """
        Get a dictionary representation of the current game state.

        Returns:
            Dictionary containing score, state, bird info, and pipe info
        """
        return {
            'score': self.score,
            'state': self.state,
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
                }
                for pipe in self.pipes
            ]
        }