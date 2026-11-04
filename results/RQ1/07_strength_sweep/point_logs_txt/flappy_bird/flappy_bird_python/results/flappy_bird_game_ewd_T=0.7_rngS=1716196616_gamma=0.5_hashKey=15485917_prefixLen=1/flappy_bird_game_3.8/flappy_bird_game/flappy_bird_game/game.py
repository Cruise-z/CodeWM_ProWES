"""Game orchestration for the Flappy Bird game."""

from typing import List, Dict, Optional
from flappy_bird_game.bird import Bird
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.collision import bird_hits_boundary, bird_hits_pipe


class Game:
    """Orchestrates the Flappy Bird game mechanics.
    
    This class manages the game state, bird, pipes, and handles the step-by-step
    execution of game mechanics including gravity, movement, collisions, scoring,
    and game state transitions.
    """

    def __init__(self, world_width: int, world_height: int, gravity: float, pipe_speed: float):
        """Initialize a new Game instance.
        
        Args:
            world_width: Width of the game world
            world_height: Height of the game world
            gravity: Gravity acceleration applied to the bird
            pipe_speed: Speed at which pipes move horizontally
        """
        self.world_width: int = world_width
        self.world_height: int = world_height
        self.gravity: float = gravity
        self.pipe_speed: float = pipe_speed
        
        # Initialize bird at center of world
        self.bird: Bird = Bird(
            x=world_width // 3,
            y=world_height // 2,
            width=30,
            height=20,
            flap_impulse=-8.0
        )
        
        # Initialize pipes list
        self.pipes: List[Pipe] = []
        
        # Game state and scoring
        self.score: int = 0
        self.state: str = 'running'  # 'running', 'game_over', 'completed'
        self.end_when_no_pipes: bool = False

    def flap(self) -> None:
        """Make the bird flap, applying an upward impulse."""
        if self.state == 'running':
            self.bird.flap()

    def step(self) -> None:
        """Execute one step of the game mechanics.
        
        This method applies gravity, updates positions, checks collisions,
        handles scoring, and manages game state transitions.
        """
        if self.state != 'running':
            return
            
        # Apply gravity to the bird
        self.bird.apply_gravity(self.gravity)
        
        # Update bird position
        self.bird.update_position()
        
        # Move pipes
        for pipe in self.pipes:
            pipe.move(-self.pipe_speed)
            
        # Check for boundary collisions
        if bird_hits_boundary(self.bird, self.world_height):
            self._game_over()
            return
            
        # Check for pipe collisions
        for pipe in self.pipes:
            if pipe.active and bird_hits_pipe(self.bird, pipe, self.world_height):
                self._game_over()
                return
                
        # Scoring logic
        for pipe in self.pipes:
            if pipe.active and not pipe.scored:
                # Check if bird passed the pipe
                if self.bird.x > pipe.x + pipe.width:
                    pipe.scored = True
                    self.score += 1
                    
        # Deactivate pipes that are off-screen
        self.pipes = [pipe for pipe in self.pipes if pipe.x + pipe.width > 0]
        
        # Check for game completion condition
        if self.end_when_no_pipes and len(self.pipes) == 0:
            self.state = 'completed'

    def add_pipe(self, x: float, width: int, gap_y: float, gap_size: int) -> Pipe:
        """Add a new pipe to the game.
        
        Args:
            x: Horizontal position of the pipe
            width: Width of the pipe
            gap_y: Vertical center of the gap in the pipe
            gap_size: Height of the gap in the pipe
            
        Returns:
            The newly created Pipe instance
        """
        pipe = Pipe(x=x, width=width, gap_y=gap_y, gap_size=gap_size)
        self.pipes.append(pipe)
        return pipe

    def reset(self) -> None:
        """Reset the game to its initial state.
        
        This restores the bird to its starting position, clears pipes,
        resets score, and sets the game state back to running.
        """
        # Reset bird to initial position
        self.bird.reset(
            x=self.world_width // 3,
            y=self.world_height // 2
        )
        
        # Clear pipes
        self.pipes.clear()
        
        # Reset score and state
        self.score = 0
        self.state = 'running'

    def get_state(self) -> Dict[str, object]:
        """Get the current game state as a dictionary.
        
        Returns:
            Dictionary containing current score and game state
        """
        return {
            'score': self.score,
            'state': self.state
        }

    def _game_over(self) -> None:
        """Transition the game to game over state.
        
        This method sets the game state to 'game_over' and marks the bird
        as collided.
        """
        self.state = 'game_over'
        self.bird.collided = True