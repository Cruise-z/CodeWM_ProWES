"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

import pygame
from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Main game class that manages the game lifecycle and interactions.
    
    This class coordinates the snake movement, food generation, and collision
    detection to create a complete snake game experience.
    """
    
    def __init__(self, grid_size: Tuple[int, int] = (20, 20), 
                 cell_size: int = 20, window_size: Tuple[int, int] = (400, 400)):
        """
        Initialize the game with specified parameters.
        
        Args:
            grid_size: The dimensions of the game grid (width, height)
            cell_size: The size of each grid cell in pixels
            window_size: The dimensions of the game window (width, height)
        """
        # Game configuration
        self._grid_size = grid_size
        self._cell_size = cell_size
        self._window_size = window_size
        
        # Initialize game objects
        self._snake = Snake()
        self._food = Food(grid_size)
        self._collision = Collision(grid_size)
        
        # Game state
        self._score = 0
        self._game_over = False
        
        # Initialize pygame
        pygame.init()
        self._screen = pygame.display.set_mode(window_size)
        pygame.display.set_caption("Python Snake Game")
        self._clock = pygame.time.Clock()
        
    def _handle_input(self) -> None:
        """
        Handle user input for changing snake direction.
        
        Processes keyboard events to change the snake's movement direction
        while preventing 180-degree turns.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self._game_over = True
            elif event.type == pygame.KEYDOWN:
                if event.key == pygame.K_UP:
                    self._snake.change_direction((0, -1))
                elif event.key == pygame.K_DOWN:
                    self._snake.change_direction((0, 1))
                elif event.key == pygame.K_LEFT:
                    self._snake.change_direction((-1, 0))
                elif event.key == pygame.K_RIGHT:
                    self._snake.change_direction((1, 0))
    
    def _update_game_state(self) -> None:
        """
        Update the game state for one frame.
        
        This method handles snake movement, food consumption, and collision checking.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check if snake ate food
        head_position = self._snake.get_head()
        food_position = self._food.get_position()
        
        if self._collision.check_collision_with_food(head_position, food_position):
            # Grow snake and generate new food
            self._snake.grow()
            self._score += 1
            self._food.generate_food(self._snake.get_segments())
        
        # Check for game over conditions
        if self._collision.check_game_over(self._snake, self._food):
            self._game_over = True
    
    def _draw_game(self) -> None:
        """
        Draw the current game state to the screen.
        
        Renders the snake, food, and score on the game window.
        """
        # Fill the screen with black background
        self._screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.get_segments():
            rect = pygame.Rect(
                segment[0] * self._cell_size,
                segment[1] * self._cell_size,
                self._cell_size,
                self._cell_size
            )
            pygame.draw.rect(self._screen, (0, 255, 0), rect)
        
        # Draw food
        food_pos = self._food.get_position()
        food_rect = pygame.Rect(
            food_pos[0] * self._cell_size,
            food_pos[1] * self._cell_size,
            self._cell_size,
            self._cell_size
        )
        pygame.draw.rect(self._screen, (255, 0, 0), food_rect)
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self._score}", True, (255, 255, 255))
        self._screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()
    
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method controls the flow of the game, handling input, updating
        game state, and rendering the display until the game ends.
        """
        # Generate initial food
        self._food.generate_food(self._snake.get_segments())
        
        # Main game loop
        running = True
        while running and not self._game_over:
            # Handle input
            self._handle_input()
            
            # Update game state
            self._update_game_state()
            
            # Draw everything
            self._draw_game()
            
            # Control game speed
            self._clock.tick(10)  # 10 FPS
        
        # Display game over message
        if self._game_over:
            font = pygame.font.Font(None, 72)
            game_over_text = font.render("GAME OVER", True, (255, 255, 255))
            text_rect = game_over_text.get_rect(center=(self._window_size[0]//2, self._window_size[1]//2))
            self._screen.blit(game_over_text, text_rect)
            pygame.display.flip()
            
            # Wait a bit before quitting
            pygame.time.wait(2000)
        
        # Clean up
        pygame.quit()