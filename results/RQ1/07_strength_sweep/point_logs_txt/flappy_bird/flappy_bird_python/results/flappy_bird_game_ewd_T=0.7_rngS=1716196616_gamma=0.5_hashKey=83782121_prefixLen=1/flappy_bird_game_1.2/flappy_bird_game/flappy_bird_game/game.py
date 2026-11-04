"""Game orchestration for the Flappy Bird implementation."""

from typing import Dict, List
from .bird import Bird
from .pipe import Pipe
from .collision import bird_hits_boundary, bird_hits_pipe


class Game:
    """Orchestrates the Flappy Bird game state and mechanics.
    
    This class manages the game loop, bird physics, pipe movement,
    collision detection, scoring, and game state transitions.
    
    Attributes:
        world_width (int): The width of the game world.
        world_height (int): The height of the game world.
        gravity (float): The gravitational acceleration applied to the bird.
        pipe_speed (float): The horizontal speed at which pipes move.
        bird (Bird): The bird entity in the game.
        pipes (List[Pipe]): List of active pipes in the game.
        score (int): Current score of the game.
        state (str): Current game state ('running', 'game_over', 'completed').
        end_when_no_pipes (bool): Whether the game ends when no pipes remain.
    """

    def __init__(self, world_width: int, world_height: int, gravity: float, 
                 pipe_speed: float, end_when_no_pipes: bool = True):
        """Initialize a new Game instance.
        
        Args:
            world_width (int): The width of the game world.
            world_height (int): The height of the game world.
            gravity (float): The gravitational acceleration applied to the bird.
            pipe_speed (float): The horizontal speed at which pipes move.
            end_when_no_pipes (bool): Whether the game ends when no pipes remain.
        """
        self.world_width = world_width
        self.world_height = world_height
        self.gravity = gravity
        self.pipe_speed = pipe_speed
        self.bird = Bird(x=100, y=300, width=30, height=30)
        self.pipes: List[Pipe] = []
        self.score = 0
        self.state = 'running'
        self.end_when_no_pipes = end_when_no_pipes

    def step(self) -> None:
        """Advance the game state by one time step.
        
        Applies gravity to the bird, updates bird position, moves pipes,
        checks for collisions, and handles scoring.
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
        
        # Check boundary collision
        if bird_hits_boundary(self.bird, self.world_height):
            self.state = 'game_over'
            self.bird.collided = True
            return
        
        # Check pipe collisions
        for pipe in self.pipes:
            if not pipe.active:
                continue
                
            if bird_hits_pipe(self.bird, pipe, self.world_height):
                self.state = 'game_over'
                self.bird.collided = True
                return
            
            # Check if bird passed the pipe for scoring
            if not pipe.scored and pipe.x + pipe.width < self.bird.x:
                self.score += 1
                pipe.scored = True
        
        # Check if game should end due to no active pipes
        if self.end_when_no_pipes and not any(pipe.active for pipe in self.pipes):
            self.state = 'completed'

    def flap(self) -> None:
        """Make the bird flap, applying an upward impulse to its velocity."""
        if self.state == 'running':
            self.bird.flap()

    def add_pipe(self, x: float, width: int, gap_y: float, gap_size: int) -> Pipe:
        """Add a new pipe to the game.
        
        Args:
            x (float): The x-coordinate of the pipe.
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
        """Reset the game to its initial state.
        
        Resets the bird's position and velocity, clears pipes,
        resets score, and sets the game state back to running.
        """
        self.bird.reset(x=100, y=300)
        self.pipes.clear()
        self.score = 0
        self.state = 'running'

    def get_state(self) -> Dict:
        """Get the current game state as a dictionary.
        
        Returns:
            Dict: A dictionary containing the current game state including:
                - score (int): Current score
                - game_over (bool): Whether the game is over
                - completed (bool): Whether the game is completed
                - bird (Dict): Bird's state (x, y, vy, alive, collided)
                - pipes (List[Dict]): List of pipe states (x, width, gap_y, gap_size, active, scored)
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
            pipe_state = {
                'x': pipe.x,
                'width': pipe.width,
                'gap_y': pipe.gap_y,
                'gap_size': pipe.gap_size,
                'active': pipe.active,
                'scored': pipe.scored
            }
            pipes_state.append(pipe_state)
        
        return {
            'score': self.score,
            'game_over': self.state == 'game_over',
            'completed': self.state == 'completed',
            'bird': bird_state,
            'pipes': pipes_state
        }