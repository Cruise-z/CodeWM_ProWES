"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

from typing import Tuple
import pygame
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """Main game class that orchestrates the game lifecycle."""
    
    def __init__(self, width: int = 800, height: int = 600, 
                 grid_width: int = 20, grid_height: int = 15,
                 segment_size: int = 20) -> None:
        """
        Initialize the game with specified dimensions and parameters.
        
        Args:
            width: The width of the game window
            height: The height of the game window
            grid_width: Number of columns in the game grid
            grid_height: Number of rows in the game grid
            segment_size: The size of each grid cell
        """
        self.width = width
        self.height = height
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.segment_size = segment_size
        
        # Initialize game components
        self.snake = Snake(
            initial_position=(100, 100),
            initial_direction=(1, 0),
            segment_size=segment_size
        )
        self.food = Food(
            grid_width=grid_width,
            grid_height=grid_height,
            segment_size=segment_size
        )
        self.collision = Collision(
            grid_width=grid_width,
            grid_height=grid_height,
            segment_size=segment_size
        )
        
        # Initialize Pygame display
        self.screen = pygame.display.set_mode((width, height))
        pygame.display.set_caption("Python Snake Game")
        self.clock = pygame.time.Clock()
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Handles user input, updates game state, and renders the game.
        
        Returns:
            A string indicating the game result ("quit", "game_over")
        """
        running = True
        game_over = False
        
        # Main game loop
        while running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
                    if game_over and event.key == pygame.K_SPACE:
                        # Reset game if space is pressed after game over
                        self._reset_game()
                        game_over = False
                    elif not game_over:
                        # Handle direction changes
                        if event.key == pygame.K_UP:
                            self.snake.change_direction((0, -1))
                        elif event.key == pygame.K_DOWN:
                            self.snake.change_direction((0, 1))
                        elif event.key == pygame.K_LEFT:
                            self.snake.change_direction((-1, 0))
                        elif event.key == pygame.K_RIGHT:
                            self.snake.change_direction((1, 0))
            
            if not game_over:
                # Update game state
                self.snake.move()
                
                # Check for collisions
                collision_result = self.collision.check_collision(self.snake, self.food)
                
                if collision_result == "food":
                    # Snake ate food
                    self.snake.grow()
                    self.food.generate_food()
                elif collision_result in ["self", "boundary"]:
                    # Game over conditions
                    game_over = True
                    
            # Render everything
            self._render()
            
            # Control game speed
            self.clock.tick(10)  # 10 FPS
            
        return "quit"
    
    def _render(self) -> None:
        """
        Render the game state to the screen.
        
        Draws the snake, food, and any game over message.
        """
        # Fill the screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self.snake.get_segments():
            pygame.draw.rect(
                self.screen,
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self.segment_size, self.segment_size)
            )
        
        # Draw food
        food_pos = self.food.get_position()
        pygame.draw.rect(
            self.screen,
            (255, 0, 0),  # Red color
            pygame.Rect(food_pos[0], food_pos[1], self.segment_size, self.segment_size)
        )
        
        # Draw game over message if needed
        if self._is_game_over():
            font = pygame.font.Font(None, 74)
            text = font.render("Game Over!", True, (255, 255, 255))
            text_rect = text.get_rect(center=(self.width//2, self.height//2))
            self.screen.blit(text, text_rect)
            
            font_small = pygame.font.Font(None, 36)
            restart_text = font_small.render("Press SPACE to restart", True, (255, 255, 255))
            restart_rect = restart_text.get_rect(center=(self.width//2, self.height//2 + 50))
            self.screen.blit(restart_text, restart_rect)
        
        # Update display
        pygame.display.flip()
    
    def _is_game_over(self) -> bool:
        """
        Check if the game is currently in a game over state.
        
        Returns:
            True if game is over, False otherwise
        """
        # Check if snake has collided with itself or boundaries
        head_x, head_y = self.snake.get_head_position()
        
        # Check self collision
        if self.snake.check_collision_with_self():
            return True
            
        # Check boundary collision
        if (head_x < 0 or head_x >= self.grid_width * self.segment_size or
            head_y < 0 or head_y >= self.grid_height * self.segment_size):
            return True
            
        return False
    
    def _reset_game(self) -> None:
        """
        Reset the game to its initial state.
        """
        # Reset snake
        self.snake = Snake(
            initial_position=(100, 100),
            initial_direction=(1, 0),
            segment_size=self.segment_size
        )
        
        # Reset food
        self.food.generate_food()