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
    Main game class that orchestrates the Snake game.
    
    This class manages the game state, handles user input, updates game objects,
    and controls the main game loop.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600,
                 grid_width: int = 40, grid_height: int = 30,
                 segment_size: int = 20) -> None:
        """
        Initialize the Game with specified dimensions and settings.
        
        Args:
            screen_width: Width of the game window in pixels
            screen_height: Height of the game window in pixels
            grid_width: Width of the game grid in segments
            grid_height: Height of the game grid in segments
            segment_size: Size of each grid segment in pixels
        """
        # Game window setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.segment_size = segment_size
        
        # Initialize game objects
        initial_snake_pos = (grid_width // 2 * segment_size,
                           grid_height // 2 * segment_size)
        self.snake = Snake(initial_snake_pos, segment_size)
        self.food = Food(grid_width, grid_height, segment_size)
        self.collision = Collision(grid_width, grid_height, segment_size)
        
        # Game state
        self.running = False
        self.score = 0
        self.game_over = False
        
    def handle_input(self) -> None:
        """
        Handle user input for changing snake direction.
        
        This method checks for keyboard input to change the snake's direction
        while preventing 180-degree turns.
        """
        keys = pygame.key.get_pressed()
        current_direction = self.snake.direction
        
        # Determine new direction based on key presses
        new_direction = current_direction
        if keys[pygame.K_UP] and current_direction != (0, 1):
            new_direction = (0, -1)
        elif keys[pygame.K_DOWN] and current_direction != (0, -1):
            new_direction = (0, 1)
        elif keys[pygame.K_LEFT] and current_direction != (1, 0):
            new_direction = (-1, 0)
        elif keys[pygame.K_RIGHT] and current_direction != (-1, 0):
            new_direction = (1, 0)
            
        # Update snake direction if changed
        if new_direction != current_direction:
            self.snake.change_direction(new_direction)
    
    def update(self) -> None:
        """
        Update game state for one frame.
        
        This method handles snake movement, collision checking, and food consumption.
        """
        if self.game_over:
            return
            
        # Move the snake
        self.snake.move()
        
        # Check for collisions
        if self.collision.check_boundary_collision(self.snake):
            self.game_over = True
            return
            
        if self.collision.check_self_collision(self.snake):
            self.game_over = True
            return
            
        # Check if snake ate food
        if self.collision.check_collision(self.snake, self.food):
            self.snake.grow()
            self.food.generate_food()
            self.score += 1
    
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        This method initializes the game window, handles events, updates game state,
        and renders the game until the game is over.
        
        Returns:
            A string indicating the game result ("game_over" or "quit")
        """
        # Initialize Pygame
        pygame.init()
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Python Snake Game")
        clock = pygame.time.Clock()
        
        # Set up font for score display
        font = pygame.font.Font(None, 36)
        
        self.running = True
        self.game_over = False
        
        # Main game loop
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                elif event.type == pygame.KEYDOWN:
                    if event.key == pygame.K_ESCAPE:
                        self.running = False
                    elif event.key == pygame.K_r and self.game_over:
                        # Reset game
                        self.__init__(self.screen_width, self.screen_height,
                                    self.grid_width, self.grid_height,
                                    self.segment_size)
            
            if not self.game_over:
                # Handle input and update game state
                self.handle_input()
                self.update()
            
            # Render everything
            screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw snake
            for segment in self.snake.get_all_segments():
                pygame.draw.rect(screen, (0, 255, 0), 
                               pygame.Rect(segment[0], segment[1], 
                                         self.segment_size, self.segment_size))
            
            # Draw food
            food_pos = self.food.get_position()
            pygame.draw.rect(screen, (255, 0, 0), 
                           pygame.Rect(food_pos[0], food_pos[1], 
                                     self.segment_size, self.segment_size))
            
            # Draw score
            score_text = font.render(f"Score: {self.score}", True, (255, 255, 255))
            screen.blit(score_text, (10, 10))
            
            # Draw game over message if needed
            if self.game_over:
                game_over_text = font.render("Game Over! Press R to restart", 
                                           True, (255, 255, 255))
                text_rect = game_over_text.get_rect(center=(self.screen_width//2, 
                                                          self.screen_height//2))
                screen.blit(game_over_text, text_rect)
            
            # Update display
            pygame.display.flip()
            
            # Control game speed
            clock.tick(10)  # 10 FPS
        
        # Clean up
        pygame.quit()
        
        if self.game_over:
            return "game_over"
        else:
            return "quit"