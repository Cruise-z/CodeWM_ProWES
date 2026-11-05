"""
Game orchestration module for the Flappy Bird game.
Handles step sequencing, gravity/movement application, collision checks,
scoring, reset, and completion handling.
"""

from typing import Dict, List
from .bird import Bird
from .pipe import Pipe
from .collision import bird_hits_boundary, bird_hits_pipe


class Game:
    """
    Main game class that orchestrates the Flappy Bird gameplay.
    
    Attributes:
        world_width (int): Width of the game world
        world_height (int): Height of the game world
        gravity (float): Gravity acceleration applied to the bird
        pipe_speed (float): Speed at which pipes move horizontally
        bird (Bird): The bird character in the game
        pipes (List[Pipe]): List of active pipes in the game
        score (int): Current game score
        state (str): Current game state ('running', 'game_over', 'completed')
        end_when_no_pipes (bool): Whether game ends when no pipes remain
    """
    
    def __init__(self, world_width: int, world_height: int, gravity: float, 
                 pipe_speed: float, end_when_no_pipes: bool = True) -> None:
        """
        Initialize a new Game instance.
        
        Args:
            world_width (int): Width of the game world
            world_height (int): Height of the game world
            gravity (float): Gravity acceleration applied to the bird
            pipe_speed (float): Speed at which pipes move horizontally
            end_when_no_pipes (bool): Whether game ends when no pipes remain
        """
        self.world_width = world_width
        self.world_height = world_height
        self.gravity = gravity
        self.pipe_speed = pipe_speed
        self.bird = Bird(x=100, y=300, width=30, height=20)
        self.pipes: List[Pipe] = []
        self.score = 0
        self.state = "running"
        self.end_when_no_pipes = end_when_no_pipes
    
    def flap(self) -> None:
        """
        Make the bird flap, applying upward impulse to its vertical velocity.
        """
        if self.state == "running":
            self.bird.flap()
    
    def step(self) -> None:
        """
        Advance the game by one time step.
        Applies gravity, updates positions, checks collisions, and handles scoring.
        """
        # Early exit if game is not running
        if self.state != "running":
            return
        
        # Apply gravity to bird
        self.bird.apply_gravity(self.gravity)
        
        # Update bird position
        self.bird.update_position()
        
        # Check boundary collision
        if bird_hits_boundary(self.bird, self.world_height):
            self.state = "game_over"
            self.bird.collided = True
            return
        
        # Move pipes
        for pipe in self.pipes:
            pipe.move(-self.pipe_speed)
        
        # Check pipe collisions
        for pipe in self.pipes:
            if not pipe.active:
                continue
                
            if bird_hits_pipe(self.bird, pipe, self.world_height):
                self.state = "game_over"
                self.bird.collided = True
                return
        
        # Handle scoring and pipe cleanup
        self._handle_scoring_and_cleanup()
        
        # Check for game completion
        if self.end_when_no_pipes and not any(pipe.active for pipe in self.pipes):
            self.state = "completed"
    
    def _handle_scoring_and_cleanup(self) -> None:
        """
        Internal method to handle scoring when bird passes pipes
        and clean up inactive pipes.
        """
        # Mark scored pipes and remove inactive pipes
        for pipe in self.pipes[:]:  # Iterate over a copy to safely remove items
            # Check if bird has passed this pipe and it hasn't been scored yet
            if (pipe.active and 
                not pipe.scored and 
                pipe.x + pipe.width < self.bird.x):
                
                # Score for passing the pipe
                self.score += 1
                pipe.scored = True
            
            # Remove pipes that have moved off-screen
            if pipe.x + pipe.width < 0:
                pipe.active = False
                if not pipe.scored:
                    # If pipe wasn't scored before leaving screen, still score it
                    self.score += 1
                    pipe.scored = True
        
        # Clean up inactive pipes
        self.pipes = [pipe for pipe in self.pipes if pipe.active]
    
    def add_pipe(self, x: float, width: int, gap_y: float, gap_size: int) -> Pipe:
        """
        Add a new pipe to the game.
        
        Args:
            x (float): Horizontal position of the pipe
            width (int): Width of the pipe
            gap_y (float): Vertical position of the gap center
            gap_size (int): Height of the gap between pipe sections
            
        Returns:
            Pipe: The newly created pipe object
        """
        pipe = Pipe(x=x, width=width, gap_y=gap_y, gap_size=gap_size)
        self.pipes.append(pipe)
        return pipe
    
    def reset(self) -> None:
        """
        Reset the game to its initial state.
        """
        # Reset bird
        self.bird.reset(x=100, y=300)
        
        # Clear pipes
        self.pipes.clear()
        
        # Reset score and state
        self.score = 0
        self.state = "running"
    
    def get_state(self) -> Dict[str, object]:
        """
        Get the current game state as a dictionary.
        
        Returns:
            Dict[str, object]: Dictionary containing game state information
        """
        return {
            "score": self.score,
            "game_over": self.state == "game_over",
            "completed": self.state == "completed",
            "bird": {
                "x": self.bird.x,
                "y": self.bird.y,
                "vy": self.bird.vy,
                "alive": self.bird.alive,
                "collided": self.bird.collided
            },
            "pipes": [
                {
                    "x": pipe.x,
                    "width": pipe.width,
                    "gap_y": pipe.gap_y,
                    "gap_size": pipe.gap_size,
                    "active": pipe.active,
                    "scored": pipe.scored
                }
                for pipe in self.pipes
            ]
        }