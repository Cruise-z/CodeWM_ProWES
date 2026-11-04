"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

from typing import Tuple, List
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake game.
    
    This class manages the game loop, handles user input, updates game state,
    and renders the game components.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600, 
                 segment_size: int = 20) -> None:
        """
        Initialize a new Game instance.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            segment_size: Size of each snake segment in pixels
        """
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._segment_size = segment_size
        
        # Calculate grid dimensions based on screen size and segment size
        self._grid_width = screen_width // segment_size
        self._grid_height = screen_height // segment_size
        
        # Initialize game components
        self._snake = Snake((screen_width // 2, screen_height // 2), segment_size)
        self._food = Food(self._grid_width, self._grid_height, segment_size)
        self._collision = Collision(screen_width, screen_height, segment_size)
        
        # Game state
        self._game_over = False
        self._score = 0
        
        # Initialize pygame display
        pygame.display.set_caption("Snake Game")
        self._screen = pygame.display.set_mode((screen_width, screen_height))
        self._clock = pygame.time.Clock()
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Controls the game flow including input handling, updating game state,
        collision detection, and rendering.
        
        Returns:
            String indicating the game result ("game_over" or "quit")
        """
        # Generate initial food
        self._food.generate_food(self._snake.get_segments())
        
        # Main game loop
        running = True
        while running and not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
                    # Handle keyboard input for snake direction
                    if event.key == pygame.K_UP:
                        self._snake.change_direction((0, -1))
                    elif event.key == pygame.K_DOWN:
                        self._snake.change_direction((0, 1))
                    elif event.key == pygame.K_LEFT:
                        self._snake.change_direction((-1, 0))
                    elif event.key == pygame.K_RIGHT:
                        self._snake.change_direction((1, 0))
                        
            # Update game state
            if not self._game_over:
                # Move the snake
                self._snake.move()
                
                # Check for collisions
                head_position = self._snake.get_head_position()
                snake_segments = self._snake.get_segments()
                
                # Check boundary collision
                if self._collision.check_boundary_collision(head_position):
                    self._game_over = True
                    
                # Check self collision
                if self._collision.check_self_collision(snake_segments):
                    self._game_over = True
                    
                # Check food collision
                food_position = self._food.get_position()
                if self._collision.check_food_collision(head_position, food_position):
                    # Snake ate food
                    self._snake.grow()
                    self._score += 1
                    self._food.set_eaten()
                    
                # Generate new food if needed
                if self._food.is_eaten():
                    self._food.generate_food(snake_segments)
                    
            # Render everything
            self._render()
            
            # Control game speed
            self._clock.tick(10)  # 10 FPS
            
        # Cleanup
        pygame.display.quit()
        pygame.quit()
        
        return "game_over" if self._game_over else "quit"
        
    def _render(self) -> None:
        """
        Render the game components on the screen.
        
        Draws the snake, food, and score on the game window.
        """
        # Fill screen with black background
        self._screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.get_segments():
            pygame.draw.rect(
                self._screen,
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self._segment_size, self._segment_size)
            )
            
        # Draw food
        food_pos = self._food.get_position()
        pygame.draw.rect(
            self._screen,
            (255, 0, 0),  # Red color
            pygame.Rect(food_pos[0], food_pos[1], self._segment_size, self._segment_size)
        )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self._score}", True, (255, 255, 255))
        self._screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()
        
    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            Current score as integer
        """
        return self._score
        
    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if game is over, False otherwise
        """
        return self._game_over