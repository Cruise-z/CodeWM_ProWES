"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and manages the interaction
between the snake, food, and collision detection systems.
"""

from typing import Tuple, Optional
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the snake game mechanics.
    
    This class handles the game loop, user input, and coordination between
    the snake, food, and collision systems.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600, 
                 segment_size: int = 20, fps: int = 10) -> None:
        """
        Initialize the game with specified parameters.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            segment_size: Size of each snake segment and food item in pixels
            fps: Frames per second for the game loop
        """
        # Game configuration
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
        self.fps = fps
        
        # Game state
        self.snake: Optional[Snake] = None
        self.food: Optional[Food] = None
        self.collision: Optional[Collision] = None
        self.running = False
        
        # Create game objects
        self._initialize_game_objects()
        
    def _initialize_game_objects(self) -> None:
        """Initialize all game objects with appropriate parameters."""
        # Calculate grid dimensions based on screen size and segment size
        grid_width = self.screen_width // self.segment_size
        grid_height = self.screen_height // self.segment_size
        
        # Create snake at center of screen
        initial_x = (self.screen_width // 2) // self.segment_size * self.segment_size
        initial_y = (self.screen_height // 2) // self.segment_size * self.segment_size
        initial_position = (initial_x, initial_y)
        
        # Initialize game components
        self.snake = Snake(initial_position, self.segment_size)
        self.food = Food(grid_width, grid_height, self.segment_size)
        self.collision = Collision(self.screen_width, self.screen_height, self.segment_size)
        
    def _handle_input(self) -> None:
        """Handle keyboard input for changing snake direction."""
        keys = pygame.key.get_pressed()
        
        # Define direction mappings
        directions = {
            pygame.K_UP: (0, -1),
            pygame.K_DOWN: (0, 1),
            pygame.K_LEFT: (-1, 0),
            pygame.K_RIGHT: (1, 0)
        }
        
        # Change direction based on pressed keys (only if key is pressed)
        for key, direction in directions.items():
            if keys[key]:
                self.snake.change_direction(direction)
                break
                
    def _update_game_state(self) -> bool:
        """
        Update the game state for one frame.
        
        Returns:
            True if game should continue, False if game over
        """
        # Move the snake
        self.snake.move()
        
        # Check for collisions
        snake_head = self.snake.head
        food_position = self.food.position
        
        # Check snake-food collision
        if self.collision.check_snake_food_collision(snake_head, food_position):
            # Grow the snake and generate new food
            self.snake.grow()
            self.food.generate_food()
            
        # Check wall collision
        if self.collision.check_wall_collision(snake_head):
            return False
            
        # Check self collision
        if self.collision.check_self_collision(self.snake.segments):
            return False
            
        return True
        
    def _draw_game(self, screen: pygame.Surface) -> None:
        """
        Draw all game elements to the screen.
        
        Args:
            screen: Pygame surface to draw on
        """
        # Fill screen with black background
        screen.fill((0, 0, 0))
        
        # Draw food
        pygame.draw.rect(screen, (255, 0, 0), self.food.get_rect())
        
        # Draw snake
        for segment in self.snake.segments:
            segment_rect = pygame.Rect(segment[0], segment[1], self.segment_size, self.segment_size)
            pygame.draw.rect(screen, (0, 255, 0), segment_rect)
            
        # Draw grid lines (optional visual aid)
        for x in range(0, self.screen_width, self.segment_size):
            pygame.draw.line(screen, (40, 40, 40), (x, 0), (x, self.screen_height))
        for y in range(0, self.screen_height, self.segment_size):
            pygame.draw.line(screen, (40, 40, 40), (0, y), (self.screen_width, y))
            
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            A string indicating the result of the game ('quit' or 'game_over')
        """
        # Initialize pygame
        pygame.init()
        
        # Create screen
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Create clock for controlling FPS
        clock = pygame.time.Clock()
        
        # Set running flag to start game loop
        self.running = True
        
        # Main game loop
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    return "quit"
                    
                # Handle keydown events
                if event.type == pygame.KEYDOWN:
                    if event.key == pygame.K_ESCAPE:
                        self.running = False
                        return "quit"
                        
            # Handle input
            self._handle_input()
            
            # Update game state
            if not self._update_game_state():
                self.running = False
                return "game_over"
                
            # Draw everything
            self._draw_game(screen)
            
            # Update display
            pygame.display.flip()
            
            # Control game speed
            clock.tick(self.fps)
            
        # Clean up
        pygame.quit()
        return "quit"