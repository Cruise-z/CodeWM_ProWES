"""Game orchestration for the Flappy Bird implementation."""

from typing import List, Dict, Any
from flappy_bird_game.bird import Bird
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.collision import bird_hits_boundary, bird_hits_pipe


class Game:
    """Orchestrates the Flappy Bird game state and logic.
    
    This class manages the game's core mechanics including:
    - Bird physics and movement
    - Pipe generation and movement
    - Collision detection
    - Scoring system
    - Game state management (running, game_over, completed)
    
    Attributes:
        world_width (int): Width of the game world.
        world_height (int): Height of the game world.
        gravity (float): Gravity constant affecting bird fall speed.
        pipe_speed (float): Speed at which pipes move horizontally.
        bird (Bird): The player-controlled bird object.
        pipes (List[Pipe]): List of active pipes in the game.
        score (int): Current game score.
        state (str): Current game state ('running', 'game_over', 'completed').
        end_when_no_pipes (bool): Whether game ends when no pipes remain.
    """
    
    def __init__(self, world_width: int, world_height: int, gravity: float, 
                 pipe_speed: float, end_when_no_pipes: bool = True) -> None:
        """Initialize a new Game instance.
        
        Args:
            world_width (int): Width of the game world.
            world_height (int): Height of the game world.
            gravity (float): Gravity constant affecting bird fall speed.
            pipe_speed (float): Speed at which pipes move horizontally.
            end_when_no_pipes (bool): Whether game ends when no pipes remain.
        """
        self.world_width = world_width
        self.world_height = world_height
        self.gravity = gravity
        self.pipe_speed = pipe_speed
        self.bird = Bird(
            x=world_width // 3,
            y=world_height // 2,
            width=30,
            height=30
        )
        self.pipes: List[Pipe] = []
        self.score = 0
        self.state = 'running'
        self.end_when_no_pipes = end_when_no_pipes
    
    def step(self) -> None:
        """Advance the game state by one time step.
        
        This method handles:
        - Applying gravity to the bird
        - Updating bird position
        - Moving pipes horizontally
        - Checking for collisions
        - Handling scoring
        - Managing game completion states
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
        
        # Check boundary collisions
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
            if pipe.active and self.bird.x > pipe.x + pipe.width:
                # Bird has passed the pipe
                pipe.active = False
                if not pipe.scored:
                    pipe.scored = True
                    self.score += 1
        
        # Remove off-screen pipes and check for game completion
        self.pipes = [pipe for pipe in self.pipes if pipe.x + pipe.width > 0]
        
        # Check if game should end due to no pipes remaining
        if self.end_when_no_pipes and len(self.pipes) == 0:
            self.state = 'completed'
    
    def flap(self) -> None:
        """Make the bird flap, applying an upward impulse."""
        if self.state == 'running':
            self.bird.flap()
    
    def add_pipe(self, x: float, width: int, gap_y: float, gap_size: int) -> Pipe:
        """Add a new pipe to the game.
        
        Args:
            x (float): Horizontal position of the pipe.
            width (int): Width of the pipe.
            gap_y (float): Vertical position of the center of the gap.
            gap_size (int): Height of the gap between pipe sections.
            
        Returns:
            Pipe: The newly created pipe object.
        """
        pipe = Pipe(x=x, width=width, gap_y=gap_y, gap_size=gap_size)
        self.pipes.append(pipe)
        return pipe
    
    def reset(self) -> None:
        """Reset the game to its initial state.
        
        This restores the bird to its starting position, clears all pipes,
        resets the score, and sets the game state back to 'running'.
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
    
    def get_state(self) -> Dict[str, Any]:
        """Get the current game state as a dictionary.
        
        Returns:
            Dict[str, Any]: A dictionary containing:
                - 'score': Current game score
                - 'state': Current game state ('running', 'game_over', 'completed')
                - 'bird': Dictionary with bird's position, velocity, and status
                - 'pipes': List of dictionaries describing active pipes
        """
        # Bird state
        bird_state = {
            'x': self.bird.x,
            'y': self.bird.y,
            'vy': self.bird.vy,
            'alive': self.bird.alive,
            'collided': self.bird.collided
        }
        
        # Pipes state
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
            'score': self.score,
            'state': self.state,
            'bird': bird_state,
            'pipes': pipes_state
        }