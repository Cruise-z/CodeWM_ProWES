"""Game orchestration for the Flappy Bird game.

This module implements the main Game class that orchestrates the game state,
manages the bird and pipes, handles physics, collision detection, scoring,
and game flow control.
"""

from typing import List, Dict, Any
from .bird import Bird
from .pipe import Pipe
from .collision import bird_hits_boundary, bird_hits_pipe


class Game:
    """Main game controller that manages the Flappy Bird game state.

    This class handles the game loop, physics simulation, collision detection,
    scoring, and game state management.
    """

    def __init__(self, world_width: int, world_height: int, gravity: float,
                 pipe_speed: float, bird_start_x: float = 100,
                 bird_start_y: float = 300) -> None:
        """Initialize a new Game instance.

        Args:
            world_width: Width of the game world in pixels
            world_height: Height of the game world in pixels
            gravity: Gravity acceleration applied to the bird
            pipe_speed: Horizontal speed at which pipes move toward the bird
            bird_start_x: Initial horizontal position of the bird
            bird_start_y: Initial vertical position of the bird
        """
        self.world_width = world_width
        self.world_height = world_height
        self.gravity = gravity
        self.pipe_speed = pipe_speed
        
        # Game state
        self.bird = Bird(
            x=bird_start_x,
            y=bird_start_y,
            width=30,
            height=20,
            flap_impulse=-8.0
        )
        self.pipes: List[Pipe] = []
        self.score = 0
        self.state = 'running'  # 'running', 'game_over', 'completed'
        self.end_when_no_pipes = False

    def flap(self) -> None:
        """Make the bird flap, applying an upward impulse to its velocity."""
        if self.state == 'running':
            self.bird.flap()

    def step(self) -> None:
        """Advance the game by one time step.

        This method applies physics, moves pipes, checks collisions,
        updates scores, and handles game state transitions.
        """
        if self.state != 'running':
            return
            
        # Apply gravity to the bird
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
            
            # Check if bird passed the pipe (scoring)
            if not pipe.scored and pipe.x + pipe.width < self.bird.x:
                pipe.scored = True
                self.score += 1
            
            # Check pipe collision
            if bird_hits_pipe(self.bird, pipe, self.world_height):
                self.state = 'game_over'
                self.bird.collided = True
                return
        
        # Check if all pipes are off-screen and end condition is met
        if self.end_when_no_pipes:
            active_pipes = [p for p in self.pipes if p.active]
            if not active_pipes:
                self.state = 'completed'

    def add_pipe(self, x: float, width: int, gap_y: float, gap_size: int) -> Pipe:
        """Add a new pipe to the game.

        Args:
            x: Horizontal position of the pipe
            width: Width of the pipe in pixels
            gap_y: Vertical center of the gap in the pipe
            gap_size: Height of the gap in pixels

        Returns:
            The newly created Pipe instance
        """
        pipe = Pipe(x=x, width=width, gap_y=gap_y, gap_size=gap_size)
        self.pipes.append(pipe)
        return pipe

    def reset(self) -> None:
        """Reset the game to its initial state.

        This restores the bird to its starting position, clears pipes,
        resets the score, and sets the game state back to 'running'.
        """
        # Reset bird
        self.bird.reset(x=100, y=300)
        
        # Clear pipes
        self.pipes.clear()
        
        # Reset game state
        self.score = 0
        self.state = 'running'

    def get_state(self) -> Dict[str, Any]:
        """Get the current game state as a dictionary.

        Returns:
            Dictionary containing current game information:
            - score: Current score
            - state: Current game state ('running', 'game_over', 'completed')
            - bird_x: Bird's horizontal position
            - bird_y: Bird's vertical position
            - bird_velocity: Bird's vertical velocity
        """
        return {
            'score': self.score,
            'state': self.state,
            'bird_x': self.bird.x,
            'bird_y': self.bird.y,
            'bird_velocity': self.bird.vy
        }