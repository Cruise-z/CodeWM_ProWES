"""
Game orchestration module for the Python Snake Game.

This module implements the main game lifecycle and manages the interaction
between the snake, food, and collision detection systems.
"""

import pygame
from typing import Tuple, Optional
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Main game controller that orchestrates the snake game lifecycle.
    
    This class manages the game loop, handles user input, updates game state,
    and renders the game elements on screen.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600,
                 grid_size: int = 20) -> None:
        """
        Initialize a new Game instance.
        
        Args:
            screen_width: The width of the game screen in pixels
            screen_height: The height of the game screen in pixels
            grid_size: The size of each grid cell in pixels
        """
        # Initialize game components
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.grid_size = grid_size
        
        # Create game objects
        self.snake = Snake(segment_size=grid_size)
        self.food = Food(grid_size=grid_size, screen_width=screen_width, 
                         screen_height=screen_height)
        self.collision = Collision(screen_width=screen_width, 
                                  screen_height=screen_height, 
                                  grid_size=grid_size)
        
        # Game state variables
        self.running = False
        self.score = 0
        self.game_over = False
        
        # Initialize pygame display
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        self.clock = pygame.time.Clock()

    def run_game(self) -> str:
        """
        Run the main game loop.
        
        This method handles the game lifecycle including event processing,
        updating game state, rendering, and checking for game over conditions.
        
        Returns:
            A string indicating the result of the game ('quit' or 'game_over')
        """
        self.running = True
        self.game_over = False
        self.score = 0
        
        # Main game loop
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    return "quit"
                
                # Handle key presses for snake direction
                if event.type == pygame.KEYDOWN and not self.game_over:
                    if event.key == pygame.K_UP:
                        self.snake.change_direction((0, -1))
                    elif event.key == pygame.K_DOWN:
                        self.snake.change_direction((0, 1))
                    elif event.key == pygame.K_LEFT:
                        self.snake.change_direction((-1, 0))
                    elif event.key == pygame.K_RIGHT:
                        self.snake.change_direction((1, 0))
            
            if not self.game_over:
                # Update game state
                self._update_game_state()
            
            # Render everything
            self._render()
            
            # Control game speed
            self.clock.tick(10)  # 10 FPS
        
        return "game_over"

    def _update_game_state(self) -> None:
        """
        Update the game state for one frame.
        
        This method handles snake movement, collision detection, and food
        generation when the snake eats food.
        """
        # Move the snake
        self.snake.move()
        
        # Check for collisions
        if self.collision.check_wall_collision(self.snake):
            self.game_over = True
            
        if self.collision.check_self_collision(self.snake):
            self.game_over = True
            
        # Check if snake ate food
        if self.collision.check_food_collision(self.snake, self.food):
            # Grow the snake
            self.snake.grow()
            
            # Increase score
            self.score += 10
            
            # Generate new food
            self.food.generate_food()
            
            # Ensure new food doesn't appear on snake
            while self._is_food_on_snake():
                self.food.generate_food()

    def _is_food_on_snake(self) -> bool:
        """
        Check if the current food position overlaps with any snake segment.
        
        Returns:
            True if food position overlaps with snake, False otherwise
        """
        food_rect = self.food.get_rect()
        for segment in self.snake.segments:
            segment_rect = pygame.Rect(segment[0], segment[1], 
                                     self.grid_size, self.grid_size)
            if segment_rect.colliderect(food_rect):
                return True
        return False

    def _render(self) -> None:
        """
        Render all game elements to the screen.
        
        This method clears the screen and draws the snake, food, and score.
        """
        # Fill the screen with black background
        self.screen.fill((0, 0, 0))
        
        # Draw food
        self.food.draw(self.screen)
        
        # Draw snake
        for segment in self.snake.segments:
            rect = pygame.Rect(segment[0], segment[1], 
                              self.grid_size, self.grid_size)
            pygame.draw.rect(self.screen, (0, 255, 0), rect)
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw game over message if needed
        if self.game_over:
            game_over_font = pygame.font.Font(None, 72)
            game_over_text = game_over_font.render("GAME OVER", True, (255, 0, 0))
            text_rect = game_over_text.get_rect(center=(self.screen_width//2, 
                                                       self.screen_height//2))
            self.screen.blit(game_over_text, text_rect)
        
        # Update the display
        pygame.display.flip()