"""Game orchestration module for the Flappy Bird implementation."""

from typing import List, Dict, Any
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
            gravity: Gravity constant applied to the bird
            pipe_speed: Speed at which pipes move horizontally
        """
        self.world_width: int = world_width
        self.world_height: int = world_height
        self.gravity: float = gravity
        self.pipe_speed: float = pipe_speed
        
        # Initialize bird at starting position
        self.bird: Bird = Bird(
            x=100.0,
            y=300.0,
            width=30,
            height=20
        )
        
        # Initialize empty list of pipes
        self.pipes: List[Pipe] = []
        
        # Game state tracking
        self.score: int = 0
        self.state: str = 'running'  # 'running', 'game_over', 'completed'
        self.end_when_no_pipes: bool = False

    def step(self) -> None:
        """
        Advance the game state by one time step.
        
        Applies physics, moves pipes, checks collisions, and updates score.
        """
        if self.state != 'running':
            return
            
        # Apply gravity to bird
        self.bird.apply_gravity(self.gravity)
        
        # Update bird position
        self.bird.update_position()
        
        # Check boundary collision
        if bird_hits_boundary(self.bird, self.world_height):
            self.state = 'game_over'
            self.bird.collided = True
            return
        
        # Move pipes and check collisions
        for pipe in self.pipes:
            if not pipe.active:
                continue
                
            # Move pipe
            pipe.move(-self.pipe_speed)
            
            # Check collision with this pipe
            if bird_hits_pipe(self.bird, pipe, self.world_height):
                self.state = 'game_over'
                self.bird.collided = True
                return
            
            # Check scoring - bird passed pipe
            if not pipe.scored and pipe.x + pipe.width < self.bird.x:
                self.score += 1
                pipe.scored = True
        
        # Remove inactive pipes (off-screen)
        self.pipes = [pipe for pipe in self.pipes if pipe.x + pipe.width > 0]
        
        # Check if game should complete (no active pipes and configured to end)
        if self.end_when_no_pipes and not any(p.active for p in self.pipes):
            self.state = 'completed'

    def flap(self) -> None:
        """
        Make the bird flap its wings.
        
        Applies an upward impulse to the bird's vertical velocity.
        """
        if self.state == 'running':
            self.bird.flap()

    def add_pipe(self, x: float, width: int, gap_y: float, gap_size: int) -> Pipe:
        """
        Add a new pipe to the game.

        Args:
            x: Horizontal position of the pipe
            width: Width of the pipe
            gap_y: Vertical center position of the gap
            gap_size: Height of the gap between pipe sections

        Returns:
            The newly created Pipe object
        """
        pipe = Pipe(x=x, width=width, gap_y=gap_y, gap_size=gap_size)
        self.pipes.append(pipe)
        return pipe

    def reset(self) -> None:
        """
        Reset the game to its initial state.
        
        Clears pipes, resets bird position, and resets score and state.
        """
        # Reset bird to initial state
        self.bird.reset(x=100.0, y=300.0)
        
        # Clear pipes
        self.pipes.clear()
        
        # Reset game state
        self.score = 0
        self.state = 'running'

    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state as a dictionary.

        Returns:
            Dictionary containing score, state, and bird position/velocity
        """
        return {
            'score': self.score,
            'state': self.state,
            'bird_x': self.bird.x,
            'bird_y': self.bird.y,
            'bird_velocity': self.bird.vy
        }