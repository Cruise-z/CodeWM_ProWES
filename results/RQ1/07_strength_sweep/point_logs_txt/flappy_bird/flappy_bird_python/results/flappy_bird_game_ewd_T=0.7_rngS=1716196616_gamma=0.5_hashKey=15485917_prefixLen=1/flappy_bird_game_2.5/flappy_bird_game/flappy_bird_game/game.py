"""Game orchestration for the Flappy Bird implementation."""

from typing import Dict, List
from flappy_bird_game.bird import Bird
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.collision import bird_hits_boundary, bird_hits_pipe


class Game:
    """Orchestrates the Flappy Bird game mechanics.

    This class manages the game state, bird, pipes, and determines
    game progression including collisions, scoring, and game over conditions.
    """

    def __init__(self, world_width: int, world_height: int, gravity: float, 
                 pipe_speed: float, end_when_no_pipes: bool = True) -> None:
        """Initialize a new Game instance.

        Args:
            world_width (int): The width of the game world.
            world_height (int): The height of the game world.
            gravity (float): The gravity constant applied to the bird.
            pipe_speed (float): The speed at which pipes move horizontally.
            end_when_no_pipes (bool): Whether the game ends when no pipes remain.
        """
        self.world_width = world_width
        self.world_height = world_height
        self.gravity = gravity
        self.pipe_speed = pipe_speed
        self.end_when_no_pipes = end_when_no_pipes
        
        # Initialize bird at starting position
        self.bird = Bird(x=100, y=300, width=30, height=30)
        
        # Initialize empty pipes list
        self.pipes: List[Pipe] = []
        
        # Game state and score tracking
        self.score = 0
        self.state = 'running'

    def flap(self) -> None:
        """Make the bird flap, applying an upward impulse to its velocity."""
        if self.bird.alive and self.state == 'running':
            self.bird.flap()

    def step(self) -> None:
        """Advance the game by one time step.

        Applies gravity to the bird, updates positions,
        checks for collisions, and handles scoring.
        """
        # Early exit if game is over
        if self.state != 'running':
            return
            
        # Apply gravity to the bird
        self.bird.apply_gravity(self.gravity)
        
        # Update bird position
        self.bird.update_position()
        
        # Check for boundary collisions
        if bird_hits_boundary(self.bird, self.world_height):
            self.state = 'game_over'
            self.bird.collided = True
            return
            
        # Move pipes and check for collisions
        for pipe in self.pipes:
            if pipe.active:
                # Move the pipe
                pipe.move(self.pipe_speed)
                
                # Check for collision with this pipe
                if bird_hits_pipe(self.bird, pipe, self.world_height):
                    self.state = 'game_over'
                    self.bird.collided = True
                    return
                    
                # Check for scoring (bird passed the pipe)
                if not pipe.scored and self.bird.x > pipe.x + pipe.width:
                    self.score += 1
                    pipe.scored = True
        
        # Check if game should end due to lack of pipes
        if self.end_when_no_pipes:
            active_pipes = [p for p in self.pipes if p.active]
            if not active_pipes:
                self.state = 'completed'

    def add_pipe(self, x: float, width: int, gap_y: float, gap_size: int) -> Pipe:
        """Add a new pipe to the game.

        Args:
            x (float): The x-coordinate of the pipe's position.
            width (int): The width of the pipe.
            gap_y (float): The y-coordinate of the center of the gap.
            gap_size (int): The height of the gap between the upper and lower pipe sections.

        Returns:
            Pipe: The newly created pipe object.
        """
        pipe = Pipe(x=x, width=width, gap_y=gap_y, gap_size=gap_size)
        self.pipes.append(pipe)
        return pipe

    def reset(self) -> None:
        """Reset the game to its initial state."""
        # Reset bird to initial position
        self.bird.reset(x=100, y=300)
        
        # Clear pipes
        self.pipes.clear()
        
        # Reset game state
        self.score = 0
        self.state = 'running'

    def get_state(self) -> Dict[str, object]:
        """Get the current game state as a dictionary.

        Returns:
            Dict[str, object]: A dictionary containing:
                - 'score': Current score
                - 'state': Current game state ('running', 'game_over', 'completed')
                - 'bird_x': Bird's x-coordinate
                - 'bird_y': Bird's y-coordinate
                - 'bird_velocity': Bird's vertical velocity
        """
        return {
            'score': self.score,
            'state': self.state,
            'bird_x': self.bird.x,
            'bird_y': self.bird.y,
            'bird_velocity': self.bird.vy
        }