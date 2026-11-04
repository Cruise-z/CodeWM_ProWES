"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the
interaction between the snake, food, and collision detection systems.
"""

from typing import List, Tuple
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake game lifecycle.
    
    This class manages the game state, handles user input, updates
    game objects, and renders the game screen.
    """
    
    def __init__(self, 
                 screen_width: int = 800,
                 screen_height: int = 600,
                 grid_width: int = 40,
                 grid_height: int = 30,
                 segment_size: int = 20,
                 initial_snake_length: int = 3) -> None:
        """
        Initialize the Game with specified parameters.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            grid_width: Width of the game grid in segments
            grid_height: Height of the game grid in segments
            segment_size: Size of each grid segment in pixels
            initial_snake_length: Initial length of the snake
        """
        # Game configuration
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._segment_size = segment_size
        
        # Initialize game objects
        initial_position = [(grid_width // 2 * segment_size, 
                           grid_height // 2 * segment_size)]
        self._snake = Snake(initial_position, segment_size)
        self._food = Food(grid_width, grid_height, segment_size)
        
        # Game state
        self._score = 0
        self._game_over = False
        self._clock = pygame.time.Clock()
        
        # Create game window
        self._screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method handles the game lifecycle including event processing,
        updating game state, and rendering the display.
        """
        # Main game loop
        running = True
        while running and not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
                    self._handle_keydown(event.key)
            
            # Update game state
            self._update()
            
            # Render the game
            self._render()
            
            # Control game speed
            self._clock.tick(10)  # 10 FPS
        
        # Clean up
        pygame.quit()
    
    def _handle_keydown(self, key: int) -> None:
        """
        Handle keyboard input to control snake direction.
        
        Args:
            key: The pressed key code
        """
        # Define direction mappings
        directions = {
            pygame.K_UP: (0, -1),
            pygame.K_DOWN: (0, 1),
            pygame.K_LEFT: (-1, 0),
            pygame.K_RIGHT: (1, 0)
        }
        
        # Change direction if valid key is pressed
        if key in directions:
            self._snake.change_direction(directions[key])
    
    def _update(self) -> None:
        """
        Update game state for one frame.
        
        This method handles snake movement, collision detection,
        and food consumption.
        """
        # Move the snake
        self._snake.move()
        
        # Get snake head rectangle for collision checks
        head_rect = self._snake.get_rect(self._snake.head)
        
        # Check for collisions
        self._check_collisions(head_rect)
        
        # Check if snake ate food
        if self._is_food_eaten(head_rect):
            self._eat_food()
    
    def _check_collisions(self, head_rect: pygame.Rect) -> None:
        """
        Check for various collision conditions.
        
        Args:
            head_rect: Rectangle representing the snake head position
        """
        # Check boundary collision
        if Collision.check_boundary_collision(
                head_rect, self._screen_width, self._screen_height):
            self._game_over = True
        
        # Check self collision
        if Collision.check_self_collision(head_rect, self._snake.segments):
            self._game_over = True
    
    def _is_food_eaten(self, head_rect: pygame.Rect) -> bool:
        """
        Check if the snake head has eaten the food.
        
        Args:
            head_rect: Rectangle representing the snake head position
            
        Returns:
            True if food is eaten, False otherwise
        """
        food_rect = self._food.get_rect()
        return Collision.check_collision(head_rect, food_rect)
    
    def _eat_food(self) -> None:
        """
        Handle food consumption by the snake.
        
        This increases the snake's length and score, and generates new food.
        """
        # Grow the snake
        self._snake.grow()
        
        # Increase score
        self._score += 10
        
        # Generate new food
        self._food.generate_food()
    
    def _render(self) -> None:
        """
        Render the game screen.
        
        This method draws the snake, food, and score on the screen.
        """
        # Fill screen with black background
        self._screen.fill((0, 0, 0))
        
        # Draw food
        food_rect = self._food.get_rect()
        pygame.draw.rect(self._screen, (255, 0, 0), food_rect)
        
        # Draw snake
        for segment in self._snake.segments:
            segment_rect = self._snake.get_rect(segment)
            pygame.draw.rect(self._screen, (0, 255, 0), segment_rect)
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self._score}", True, (255, 255, 255))
        self._screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()