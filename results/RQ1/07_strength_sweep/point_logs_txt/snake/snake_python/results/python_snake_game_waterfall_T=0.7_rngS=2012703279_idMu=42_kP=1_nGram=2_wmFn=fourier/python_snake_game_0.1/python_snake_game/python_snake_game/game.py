"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

import pygame
from typing import Tuple, Optional
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake game logic.
    
    This class manages the game state, including the snake, food, and
    collision detection. It handles the main game loop and user input.
    """
    
    def __init__(self, 
                 screen_width: int = 800,
                 screen_height: int = 600,
                 grid_width: int = 40,
                 grid_height: int = 30,
                 segment_size: int = 20,
                 initial_snake_position: Tuple[int, int] = (400, 300)) -> None:
        """
        Initialize the Game instance.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            grid_width: Width of the game grid in segments
            grid_height: Height of the game grid in segments
            segment_size: Size of each grid segment in pixels
            initial_snake_position: Initial position of the snake (x, y)
        """
        # Game configuration
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.segment_size = segment_size
        
        # Initialize game objects
        self.snake = Snake(initial_snake_position, segment_size)
        self.food = Food(grid_width, grid_height, segment_size)
        self.collision = Collision(grid_width, grid_height, segment_size)
        
        # Game state
        self.running = False
        self.score = 0
        self.game_over = False
        
        # Pygame setup
        self.screen = None
        self.clock = None
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        This method initializes Pygame, sets up the game window, and runs
        the main game loop until the game ends.
        
        Returns:
            A string indicating the final game status ("game_over" or "quit")
        """
        # Initialize Pygame
        pygame.init()
        
        # Setup display
        self.screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Python Snake Game")
        self.clock = pygame.time.Clock()
        
        # Set up font for score display
        font = pygame.font.Font(None, 36)
        
        # Main game loop
        self.running = True
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                elif event.type == pygame.KEYDOWN:
                    if not self.game_over:
                        # Handle snake direction changes
                        if event.key == pygame.K_UP:
                            self.snake.change_direction((0, -1))
                        elif event.key == pygame.K_DOWN:
                            self.snake.change_direction((0, 1))
                        elif event.key == pygame.K_LEFT:
                            self.snake.change_direction((-1, 0))
                        elif event.key == pygame.K_RIGHT:
                            self.snake.change_direction((1, 0))
                    else:
                        # Restart game on spacebar after game over
                        if event.key == pygame.K_SPACE:
                            self.restart_game()
            
            if not self.game_over:
                # Update game state
                self.update_game_state()
            
            # Render everything
            self.render_game(font)
            
            # Control game speed
            self.clock.tick(10)  # 10 FPS
        
        # Clean up
        pygame.quit()
        return "quit" if not self.game_over else "game_over"
    
    def update_game_state(self) -> None:
        """
        Update the game state for one frame.
        
        This method handles snake movement, collision checking, and food
        consumption logic.
        """
        # Move the snake
        self.snake.move()
        
        # Check for collisions
        if (self.collision.check_wall_collision(self.snake) or 
            self.collision.check_self_collision(self.snake)):
            self.game_over = True
            return
        
        # Check if snake ate food
        if self.collision.check_food_collision(self.snake, self.food):
            # Grow the snake
            self.snake.grow()
            
            # Increase score
            self.score += 10
            
            # Generate new food
            self.food.generate_food()
    
    def render_game(self, font) -> None:
        """
        Render the current game state to the screen.
        
        Args:
            font: Pygame font object for rendering text
        """
        # Fill screen with black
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
        
        # Draw score
        score_text = font.render(f"Score: {self.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw game over message if needed
        if self.game_over:
            game_over_text = font.render("Game Over! Press SPACE to restart", True, (255, 255, 255))
            text_rect = game_over_text.get_rect(center=(self.screen_width//2, self.screen_height//2))
            self.screen.blit(game_over_text, text_rect)
        
        # Update display
        pygame.display.flip()
    
    def restart_game(self) -> None:
        """
        Restart the game with initial state.
        """
        self.snake.reset((400, 300))
        self.food.generate_food()
        self.score = 0
        self.game_over = False