"""Game orchestration module for the Flappy Bird implementation."""

from typing import List, Dict, Any
from .bird import Bird
from .pipe import Pipe
from .collision import bird_hits_boundary, bird_hits_pipe


class Game:
    """Orchestrates the Flappy Bird game state and logic.
    
    This class manages the game's entities (bird, pipes), handles the game loop,
    applies physics, checks collisions, manages scoring, and controls game state.
    """

    def __init__(self, world_width: int, world_height: int, gravity: float, pipe_speed: float,
                 bird_x: float = 100, bird_y: float = 300, bird_width: int = 30, bird_height: int = 20):
        """Initialize the game with world dimensions, physics parameters, and initial bird position.
        
        Args:
            world_width: Width of the game world
            world_height: Height of the game world
            gravity: Acceleration due to gravity
            pipe_speed: Speed at which pipes move horizontally
            bird_x: Initial horizontal position of the bird
            bird_y: Initial vertical position of the bird
            bird_width: Width of the bird
            bird_height: Height of the bird
        """
        self.world_width = world_width
        self.world_height = world_height
        self.gravity = gravity
        self.pipe_speed = pipe_speed
        self.bird = Bird(bird_x, bird_y, bird_width, bird_height, gravity=gravity)
        self.pipes: List[Pipe] = []
        self.score = 0
        self.state = 'running'
        self.end_when_no_pipes = True

    def flap(self) -> None:
        """Make the bird flap, applying an upward impulse to its velocity."""
        if self.state == 'running':
            self.bird.flap()

    def step(self) -> None:
        """Advance the game state by one time step.
        
        This method applies gravity to the bird, updates its position,
        moves pipes, checks for collisions, and handles scoring.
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
            if pipe.active:
                pipe.move(-self.pipe_speed)
                
                # Check for collision with this pipe
                if bird_hits_pipe(self.bird, pipe, self.world_height):
                    self.state = 'game_over'
                    self.bird.collided = True
                    return
                
                # Handle scoring when bird passes the pipe
                if not pipe.scored and pipe.x + pipe.width < self.bird.x:
                    pipe.scored = True
                    self.score += 1
        
        # Remove inactive pipes (those that have moved off-screen)
        self.pipes = [pipe for pipe in self.pipes if pipe.x + pipe.width > 0]
        
        # Check if game should end due to no active pipes
        if self.end_when_no_pipes and not any(pipe.active for pipe in self.pipes):
            self.state = 'completed'

    def add_pipe(self, x: float, width: int, gap_y: float, gap_size: int) -> Pipe:
        """Add a new pipe to the game.
        
        Args:
            x: Horizontal position of the pipe
            width: Width of the pipe
            gap_y: Vertical center of the gap
            gap_size: Height of the gap
            
        Returns:
            The newly created Pipe object
        """
        pipe = Pipe(x, width, gap_y, gap_size)
        self.pipes.append(pipe)
        return pipe

    def reset(self) -> None:
        """Reset the game to its initial state.
        
        This restores the bird to its starting position, clears pipes,
        resets the score, and sets the game state back to running.
        """
        self.bird.reset(100, 300)
        self.pipes.clear()
        self.score = 0
        self.state = 'running'

    def get_state(self) -> Dict[str, Any]:
        """Get the current game state as a dictionary.
        
        Returns:
            Dictionary containing game state information including:
            - bird: Bird position and velocity
            - pipes: List of pipe positions and states
            - score: Current score
            - game_over: Whether the game is over
            - completed: Whether the game has been completed
            - world_width: Game world width
            - world_height: Game world height
            - gravity: Gravity value
            - pipe_speed: Pipe movement speed
        """
        return {
            'bird': {
                'x': self.bird.x,
                'y': self.bird.y,
                'vy': self.bird.vy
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
            ],
            'score': self.score,
            'game_over': self.state == 'game_over',
            'completed': self.state == 'completed',
            'world_width': self.world_width,
            'world_height': self.world_height,
            'gravity': self.gravity,
            'pipe_speed': self.pipe_speed
        }