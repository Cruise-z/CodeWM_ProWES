"""Game orchestration module for the Flappy Bird implementation."""

from typing import List, Dict, Any
from .bird import Bird
from .pipe import Pipe
from .collision import (
    bird_hits_boundary,
    bird_hits_pipe
)


class Game:
    """Orchestrates the Flappy Bird game mechanics with deterministic step-by-step execution."""

    def __init__(self, world_width: int, world_height: int, gravity: float, pipe_speed: float):
        """
        Initialize the game with specified parameters.

        Args:
            world_width: Width of the game world
            world_height: Height of the game world
            gravity: Gravity acceleration applied to the bird
            pipe_speed: Speed at which pipes move horizontally
        """
        self.world_width = world_width
        self.world_height = world_height
        self.gravity = gravity
        self.pipe_speed = pipe_speed
        
        # Initialize the bird at a default position
        self.bird = Bird(
            x=100,
            y=300,
            width=30,
            height=20
        )
        
        # Initialize empty list of pipes
        self.pipes: List[Pipe] = []
        
        # Game state variables
        self.score = 0
        self.state = 'running'  # 'running', 'game_over', 'completed'
        self.end_when_no_pipes = False

    def step(self) -> None:
        """
        Execute one step of the game logic.
        
        This method applies gravity, updates positions, checks collisions,
        handles scoring, and manages game state transitions.
        """
        # Reset collision flag at start of step
        self.bird.collided = False
        
        # Apply gravity to bird
        self.bird.apply_gravity(self.gravity)
        
        # Update bird position
        self.bird.update_position()
        
        # Check for boundary collision
        if bird_hits_boundary(self.bird, self.world_height):
            self.bird.collided = True
            self.state = 'game_over'
            return
        
        # Move pipes and check for collisions
        for pipe in self.pipes:
            if not pipe.active:
                continue
                
            # Move pipe
            pipe.move(-self.pipe_speed)
            
            # Check for collision with this pipe
            if bird_hits_pipe(self.bird, pipe, self.world_height):
                self.bird.collided = True
                self.state = 'game_over'
                return
            
            # Handle scoring when bird passes pipe
            if not pipe.scored and self.bird.x > pipe.x + pipe.width:
                self.score += 1
                pipe.scored = True
        
        # Remove inactive pipes (those that have moved off-screen)
        self.pipes = [pipe for pipe in self.pipes if pipe.x + pipe.width > 0]
        
        # Check for game completion if configured and no pipes remain
        if self.end_when_no_pipes and not self.pipes:
            self.state = 'completed'

    def flap(self) -> None:
        """
        Make the bird flap if the game is running.
        
        Does nothing if the game is not running or the bird has already collided.
        """
        if self.state == 'running' and not self.bird.collided:
            self.bird.flap()

    def add_pipe(self, x: float, width: int, gap_y: float, gap_size: int) -> Pipe:
        """
        Add a new pipe to the game.

        Args:
            x: X position of the pipe
            width: Width of the pipe
            gap_y: Y position of the gap center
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
        
        This restores the bird to its starting position, clears pipes,
        resets score, and sets game state back to running.
        """
        # Reset bird to initial state
        self.bird.reset(x=100, y=300)
        
        # Clear pipes
        self.pipes.clear()
        
        # Reset score and state
        self.score = 0
        self.state = 'running'
        self.bird.collided = False

    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state as a dictionary.

        Returns:
            Dictionary containing game state information:
            - bird: Dictionary with bird's position and status
            - pipes: List of dictionaries with pipe properties
            - score: Current score
            - game_over: Boolean indicating if game is over
            - completed: Boolean indicating if game is completed
        """
        # Prepare bird state
        bird_state = {
            'x': self.bird.x,
            'y': self.bird.y,
            'vy': self.bird.vy,
            'alive': self.bird.alive,
            'collided': self.bird.collided
        }
        
        # Prepare pipes state
        pipes_state = []
        for pipe in self.pipes:
            pipes_state.append({
                'x': pipe.x,
                'width': pipe.width,
                'gap_y': pipe.gap_y,
                'gap_size': pipe.gap_size,
                'active': pipe.active,
                'scored': pipe.scored
            })
        
        return {
            'bird': bird_state,
            'pipes': pipes_state,
            'score': self.score,
            'game_over': self.state == 'game_over',
            'completed': self.state == 'completed'
        }