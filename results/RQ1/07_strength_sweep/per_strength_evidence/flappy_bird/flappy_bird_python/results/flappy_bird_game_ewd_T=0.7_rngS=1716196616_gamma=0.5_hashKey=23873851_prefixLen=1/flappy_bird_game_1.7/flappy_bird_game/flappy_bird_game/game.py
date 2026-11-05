"""Game orchestration module for the Flappy Bird implementation."""

from typing import List, Dict, Any
from .bird import Bird
from .pipe import Pipe
from .collision import bird_hits_boundary, bird_hits_pipe


class Game:
    """Orchestrates the Flappy Bird game state and logic."""

    def __init__(self, world_width: int, world_height: int, gravity: float, pipe_speed: float, 
                 end_when_no_pipes: bool = False):
        """
        Initialize a new Game instance.

        Args:
            world_width: Width of the game world
            world_height: Height of the game world
            gravity: Gravity constant applied to the bird
            pipe_speed: Speed at which pipes move leftward
            end_when_no_pipes: Whether to end game when no pipes remain
        """
        self.world_width: int = world_width
        self.world_height: int = world_height
        self.gravity: float = gravity
        self.pipe_speed: float = pipe_speed
        self.end_when_no_pipes: bool = end_when_no_pipes
        
        # Initialize bird at default position
        self.bird: Bird = Bird(x=100.0, y=300.0, width=30, height=20)
        
        # Initialize empty list of pipes
        self.pipes: List[Pipe] = []
        
        # Game state and score tracking
        self.score: int = 0
        self.state: str = 'running'  # 'running', 'game_over', 'completed'

    def step(self) -> None:
        """
        Advance the game state by one time step.
        Applies physics, movement, collision detection, and scoring.
        """
        # Early exit if game is over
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
            # Move pipe leftward
            pipe.move(-self.pipe_speed)
            
            # Skip collision checks for inactive pipes
            if not pipe.active:
                continue
                
            # Check collision with this pipe
            if bird_hits_pipe(self.bird, pipe, self.world_height):
                self.state = 'game_over'
                self.bird.collided = True
                return
                
            # Scoring: check if bird passed the pipe
            if not pipe.scored and self.bird.x > pipe.x + pipe.width:
                self.score += 1
                pipe.scored = True
                
            # Deactivate pipe if it's off-screen
            if pipe.x + pipe.width < 0:
                pipe.active = False
                
        # Check if game should end due to no active pipes
        if self.end_when_no_pipes and not any(p.active for p in self.pipes):
            self.state = 'completed'

    def flap(self) -> None:
        """
        Make the bird flap.
        This should be called when the player wants to control the bird.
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
            gap_size: Height of the gap between pipe segments

        Returns:
            The newly created Pipe object
        """
        pipe = Pipe(x=x, width=width, gap_y=gap_y, gap_size=gap_size)
        self.pipes.append(pipe)
        return pipe

    def reset(self) -> None:
        """
        Reset the game to its initial state.
        """
        # Reset bird to default position
        self.bird.reset(x=100.0, y=300.0)
        
        # Clear pipes
        self.pipes.clear()
        
        # Reset game state
        self.score = 0
        self.state = 'running'

    def get_state(self) -> Dict[str, Any]:
        """
        Get a dictionary representation of the current game state.

        Returns:
            Dictionary containing all relevant game state information
        """
        # Prepare pipe state data
        pipe_states = []
        for pipe in self.pipes:
            pipe_states.append({
                'x': pipe.x,
                'width': pipe.width,
                'gap_y': pipe.gap_y,
                'gap_size': pipe.gap_size,
                'active': pipe.active,
                'scored': pipe.scored
            })
            
        return {
            'world_width': self.world_width,
            'world_height': self.world_height,
            'gravity': self.gravity,
            'pipe_speed': self.pipe_speed,
            'bird_x': self.bird.x,
            'bird_y': self.bird.y,
            'bird_vy': self.bird.vy,
            'bird_alive': self.bird.alive,
            'pipes': pipe_states,
            'score': self.score,
            'state': self.state
        }